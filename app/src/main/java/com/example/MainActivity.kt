package com.example

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.AppLanguage
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.AgriViewModel
import com.google.firebase.FirebaseApp
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory
import com.google.firebase.appcheck.recaptcha.RecaptchaAppCheckProviderFactory

private const val TAG = "AppCheckInit"
private const val DEBUG_TOKEN_EXTRA = "FIREBASE_APPCHECK_DEBUG_TOKEN"
private const val DEBUG_STORE_PREFIX = "com.google.firebase.appcheck.debug.store."
private const val DEBUG_SECRET_KEY = "com.google.firebase.appcheck.debug.DEBUG_SECRET"
private const val RECAPTCHA_SITE_KEY_RES = "recaptcha_site_key"

fun configureAppCheck(context: Context, intent: Intent?) {
    try {
        if (FirebaseApp.getApps(context).isEmpty()) {
            FirebaseApp.initializeApp(context)
        }

        if (BuildConfig.DEBUG) {
            val debugToken = intent?.getStringExtra(DEBUG_TOKEN_EXTRA)
            if (!debugToken.isNullOrEmpty()) {
                val persistenceKey = FirebaseApp.getInstance().persistenceKey
                val prefs = context.getSharedPreferences(
                    "$DEBUG_STORE_PREFIX$persistenceKey",
                    Context.MODE_PRIVATE
                )
                prefs.edit()
                    .putString(DEBUG_SECRET_KEY, debugToken)
                    .commit()
                Log.d(TAG, "App Check debug secret configured successfully.")
            } else {
                Log.w(TAG, "No debug token found in Intent extra.")
            }

            FirebaseAppCheck.getInstance().installAppCheckProviderFactory(
                DebugAppCheckProviderFactory.getInstance()
            )
            Log.d(TAG, "DebugAppCheckProviderFactory installed.")
        } else {
            val resId = context.resources.getIdentifier(RECAPTCHA_SITE_KEY_RES, "string", context.packageName)
            if (resId != 0) {
                val siteKey = context.getString(resId)
                if (siteKey.isNotBlank()) {
                    FirebaseAppCheck.getInstance().installAppCheckProviderFactory(
                        RecaptchaAppCheckProviderFactory.getInstance(siteKey)
                    )
                    Log.d(TAG, "RecaptchaAppCheckProviderFactory installed.")
                } else {
                    Log.e(TAG, "recaptcha_site_key resource string is blank.")
                }
            } else {
                Log.e(TAG, "recaptcha_site_key string resource not found in package.")
            }
        }
    } catch (e: Exception) {
        Log.e(TAG, "Failed to initialize Firebase App Check", e)
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configureAppCheck(this, intent)
        enableEdgeToEdge()

        setContent {
            val viewModel: AgriViewModel = viewModel()
            val themeMode by viewModel.themeMode.collectAsState()
            val currentLang by viewModel.currentLanguage.collectAsState()

            MyApplicationTheme(themeMode = themeMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    NavHost(navController = navController, startDestination = "home") {
                        composable("home") {
                            HomeScreen(
                                currentLang = currentLang,
                                currentThemeMode = themeMode,
                                onLanguageChange = { viewModel.setLanguage(it) },
                                onThemeChange = { viewModel.setThemeMode(it) },
                                onNavigate = { route -> navController.navigate(route) }
                            )
                        }
                        composable("crop_list") {
                            CropListScreen(
                                viewModel = viewModel,
                                currentLang = currentLang,
                                onBack = { navController.popBackStack() },
                                onCropClick = { cropId -> navController.navigate("crop_detail/$cropId") }
                            )
                        }
                        composable(
                            route = "crop_detail/{cropId}",
                            arguments = listOf(navArgument("cropId") { type = NavType.StringType })
                        ) { backStackEntry ->
                            val cropId = backStackEntry.arguments?.getString("cropId") ?: "paddy"
                            CropDetailScreen(
                                cropId = cropId,
                                viewModel = viewModel,
                                currentLang = currentLang,
                                onBack = { navController.popBackStack() }
                            )
                        }
                        composable("ai_doctor") {
                            AiDoctorScreen(
                                viewModel = viewModel,
                                currentLang = currentLang,
                                onBack = { navController.popBackStack() }
                            )
                        }
                        composable("fertilizer_guide") {
                            FertilizerGuideScreen(
                                currentLang = currentLang,
                                onBack = { navController.popBackStack() }
                            )
                        }
                        composable("farm_diary") {
                            FarmDiaryScreen(
                                viewModel = viewModel,
                                currentLang = currentLang,
                                onBack = { navController.popBackStack() }
                            )
                        }
                        composable("advanced_tech") {
                            AdvancedTechScreen(
                                currentLang = currentLang,
                                onBack = { navController.popBackStack() }
                            )
                        }
                        composable("crop_calendar") {
                            CropCalendarScreen(
                                viewModel = viewModel,
                                currentLang = currentLang,
                                onBack = { navController.popBackStack() }
                            )
                        }
                        composable("growth_stage_guide") {
                            GrowthStageGuideScreen(
                                viewModel = viewModel,
                                currentLang = currentLang,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}
