package com.example.uthonboarding

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

data class OnboardingPage(
    val route: String,
    @DrawableRes val imageRes: Int,
    val title: String,
    val description: String
)

val onboardingPages = listOf(
    OnboardingPage(
        route = "page_1",
        imageRes = R.drawable.onboard_1,
        title = "Easy Time Management",
        description = "With management based on priority and daily tasks, we will give you convenience in managing and determining the tasks that must be done first."
    ),
    OnboardingPage(
        route = "page_2",
        imageRes = R.drawable.onboard_2,
        title = "Increase Work Effectiveness",
        description = "Time management and task determination of more important tasks will give your job statistics better and always improve."
    ),
    OnboardingPage(
        route = "page_3",
        imageRes = R.drawable.onboard_3,
        title = "Reminder Notification",
        description = "The advantage of this application is that it provides reminder notifications so you don't forget to keep doing your assignments and meet the deadline."
    )
)

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "splash") {
        // Màn hình Splash đầu tiên
        composable("splash") {
            SplashScreen(navController = navController)
        }
        // Tự động tạo 3 màn hình Onboarding
        onboardingPages.forEachIndexed { index, page ->
            composable(page.route) {
                val isLastPage = index == onboardingPages.size - 1
                OnboardingScreen(
                    navController = navController,
                    page = page,
                    isLastPage = isLastPage,
                    onNext = {
                        if (!isLastPage) {
                            navController.navigate(onboardingPages[index + 1].route)
                        }
                    },
                    onGetStarted = {
                        navController.navigate("splash") {
                            popUpTo("splash") { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}


@Composable
fun SplashScreen(navController: NavController) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.uth_logo),
                contentDescription = "UTH Logo",
                modifier = Modifier.size(150.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "UTH SmartTasks",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0055A4)
            )
            Spacer(modifier = Modifier.height(50.dp))
            Button(onClick = { navController.navigate(onboardingPages.first().route) }) {
                Text("Start Onboarding")
            }
        }
    }
}

@Composable
fun OnboardingScreen(
    navController: NavHostController,
    page: OnboardingPage,
    isLastPage: Boolean,
    onNext: () -> Unit,
    onGetStarted: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(onClick = onGetStarted) {
                Text(text = "Skip", color = Color.Gray)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Image(
            painter = painterResource(id = page.imageRes),
            contentDescription = page.title,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Tiêu đề
        Text(
            text = page.title,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = page.description,
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            color = Color.Gray,
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp, start = 16.dp, end = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = { navController.navigateUp() },
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE0E0E0)),
                modifier = Modifier.size(50.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.Black
                )
            }

            Button(
                onClick = { if (isLastPage) onGetStarted() else onNext() },
                modifier = Modifier.height(50.dp),
                shape = RoundedCornerShape(25.dp), // Bo tròn
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF007BFF))
            ) {
                Text(
                    text = if (isLastPage) "Get Started" else "Next",
                    modifier = Modifier.padding(horizontal = 24.dp),
                    fontSize = 16.sp
                )
            }
        }
    }
}
