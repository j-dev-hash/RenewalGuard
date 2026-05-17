package com.example.renewalguard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.AddCircle
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Event
import androidx.compose.material.icons.outlined.FamilyRestroom
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Savings
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.UploadFile
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material.icons.outlined.Wifi
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.renewalguard.ui.theme.RenewalGuardTheme

enum class BottomDestination(val label: String, val icon: ImageVector) {
    Home("Home", Icons.Outlined.Home),
    Calendar("Calendar", Icons.Outlined.CalendarMonth),
    Add("Add", Icons.Outlined.AddCircle),
    Alerts("Alerts", Icons.Outlined.Notifications),
    Vault("Vault", Icons.Outlined.Folder)
}

enum class ShowcaseScreen(val title: String) {
    Splash("Splash Screen"),
    Welcome("Welcome / Onboarding"),
    Auth("Login / Sign Up"),
    Categories("Category Selection"),
    ReminderSetup("Reminder Setup"),
    HomeDashboard("Home Dashboard"),
    UpcomingRenewals("Upcoming Renewals List"),
    Calendar("Renewal Calendar"),
    AddRenewal("Add Renewal Form"),
    RenewalDetail("Renewal Detail"),
    CostInsight("Cost Increase Insight"),
    Checklist("Smart Checklist"),
    AlertsCentre("Alerts Centre"),
    NotificationPreview("Notification Preview"),
    DocumentVault("Document Vault"),
    Household("Household / Family Management"),
    VisaTracker("Visa Renewal Tracker"),
    SavingsTracker("Savings Tracker"),
    SubscriptionPlans("Subscription Plans"),
    ProfileSettings("Profile & Settings"),
    EmptyState("Empty State Screens"),
    ErrorState("Error State Screens")
}

enum class RenewalPriority { High, Medium, Low }

data class RenewalItem(
    val title: String,
    val category: String,
    val provider: String,
    val dueInDays: Int,
    val cost: String,
    val priority: RenewalPriority,
    val icon: ImageVector
)

private val sampleRenewals = listOf(
    RenewalItem(
        title = "Car Insurance",
        category = "Insurance",
        provider = "Aviva",
        dueInDays = 18,
        cost = "£640/year",
        priority = RenewalPriority.High,
        icon = Icons.Outlined.DirectionsCar
    ),
    RenewalItem(
        title = "Broadband",
        category = "Utilities",
        provider = "BT",
        dueInDays = 42,
        cost = "£41/month",
        priority = RenewalPriority.Medium,
        icon = Icons.Outlined.Wifi
    ),
    RenewalItem(
        title = "Visa Renewal",
        category = "Travel",
        provider = "UKVI",
        dueInDays = 240,
        cost = "£490",
        priority = RenewalPriority.Low,
        icon = Icons.Outlined.Description
    )
)

private val allShowcaseScreens = ShowcaseScreen.entries.toList()

@Composable
fun RenewalGuardApp() {
    var destination by rememberSaveable { mutableStateOf(BottomDestination.Home) }
    var selectedScreen by rememberSaveable { mutableStateOf<ShowcaseScreen?>(null) }

    if (selectedScreen != null) {
        Scaffold(
            topBar = {
                AppTopBar(
                    title = selectedScreen!!.title,
                    onBack = { selectedScreen = null }
                )
            },
            containerColor = MaterialTheme.colorScheme.background
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                ShowcaseScreenContent(selectedScreen!!)
            }
        }
        return
    }

    Scaffold(
        topBar = {
            AppTopBar(title = destination.label)
        },
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                BottomDestination.entries.forEach { tab ->
                    NavigationBarItem(
                        selected = destination == tab,
                        onClick = { destination = tab },
                        icon = { Icon(imageVector = tab.icon, contentDescription = tab.label) },
                        label = { Text(tab.label) }
                    )
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (destination) {
                BottomDestination.Home -> HomeDashboardScreen(
                    onScreenSelected = { selectedScreen = it }
                )
                BottomDestination.Calendar -> RenewalCalendarScreen()
                BottomDestination.Add -> AddRenewalFormScreen()
                BottomDestination.Alerts -> AlertsCentreScreen()
                BottomDestination.Vault -> DocumentVaultScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    title: String,
    onBack: (() -> Unit)? = null
) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = title,
                fontWeight = FontWeight.SemiBold
            )
        },
        navigationIcon = {
            if (onBack != null) {
                IconButton(onClick = onBack) {
                    Text("Back", color = MaterialTheme.colorScheme.primary)
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
            titleContentColor = MaterialTheme.colorScheme.onBackground
        )
    )
}

@Composable
fun SectionHeader(title: String, actionLabel: String? = null, onActionClick: (() -> Unit)? = null) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        if (actionLabel != null && onActionClick != null) {
            TextButton(onClick = onActionClick) {
                Text(actionLabel)
            }
        }
    }
}

@Composable
fun PriorityBadge(priority: RenewalPriority) {
    val (text, color) = when (priority) {
        RenewalPriority.High -> "High" to Color(0xFFB3261E)
        RenewalPriority.Medium -> "Medium" to Color(0xFF1E4D9A)
        RenewalPriority.Low -> "Low" to Color(0xFF5B6473)
    }
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(color.copy(alpha = 0.12f))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(text = text, color = color, style = MaterialTheme.typography.labelMedium)
    }
}

@Composable
fun PrimaryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
    ) {
        Text(text = text, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun QuickActionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun RenewalCard(item: RenewalItem, onClick: (() -> Unit)? = null) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(item.icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(item.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text("${item.provider} • ${item.cost}", style = MaterialTheme.typography.bodySmall)
                Text("Renews in ${item.dueInDays} days", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            }
            PriorityBadge(item.priority)
        }
    }
}

@Composable
fun TimelineCard(title: String, subtitle: String, daysLeft: Int) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Text(
                text = "$daysLeft d",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun EmptyState(title: String, message: String, icon: ImageVector, actionLabel: String? = null) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(32.dp))
        }
        Spacer(modifier = Modifier.height(12.dp))
        Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
        Text(message, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant)
        if (actionLabel != null) {
            Spacer(modifier = Modifier.height(14.dp))
            Text(actionLabel, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun HomeDashboardScreen(onScreenSelected: (ShowcaseScreen) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            ElevatedCard(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Good evening, Akshara", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text("Estimated avoidable cost this year", style = MaterialTheme.typography.bodyMedium)
                    Text("£420", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    LinearProgressIndicator(
                        progress = { 0.64f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50)),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                    )
                    Text("64% of your renewals are optimizable", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
        item {
            SectionHeader("Upcoming renewals", "View all") { onScreenSelected(ShowcaseScreen.UpcomingRenewals) }
        }
        items(sampleRenewals) { renewal ->
            RenewalCard(item = renewal) { onScreenSelected(ShowcaseScreen.RenewalDetail) }
        }
        item {
            SectionHeader("Quick actions")
        }
        item {
            QuickActionCard(
                title = "Add a renewal",
                subtitle = "Capture policy, contract, or plan in 30 seconds",
                icon = Icons.Outlined.AddCircle,
                onClick = { onScreenSelected(ShowcaseScreen.AddRenewal) }
            )
        }
        item {
            QuickActionCard(
                title = "Upload important document",
                subtitle = "Keep policy docs and invoices in one secure vault",
                icon = Icons.Outlined.UploadFile,
                onClick = { onScreenSelected(ShowcaseScreen.DocumentVault) }
            )
        }
        item {
            ElevatedCard(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFFEFF3FF)),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 0.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Outlined.Warning, contentDescription = null, tint = Color(0xFF1E4D9A))
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        "Your car insurance is projected to increase by 11%. Compare now.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF153A78)
                    )
                }
            }
        }
        item {
            SectionHeader("Timeline")
        }
        item { TimelineCard("MOT reminder", "Vehicle check in 26 days", 26) }
        item { TimelineCard("Council tax annual review", "Potential direct debit change", 31) }
        item {
            SectionHeader("Design showcase", "Open all") { onScreenSelected(ShowcaseScreen.Splash) }
        }
        items(allShowcaseScreens) { screen ->
            ElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onScreenSelected(screen) },
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 1.dp)
            ) {
                Text(
                    text = screen.title,
                    modifier = Modifier.padding(14.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Composable
fun SplashScreen() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(92.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Outlined.Shield, contentDescription = null, tint = Color.White, modifier = Modifier.size(42.dp))
            }
            Spacer(modifier = Modifier.height(20.dp))
            Text("RenewalGuard", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text("Life Admin Autopilot", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.height(24.dp))
            LinearProgressIndicator(
                progress = { 0.78f },
                modifier = Modifier.width(160.dp),
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun WelcomeOnboardingScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Welcome to RenewalGuard", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text("Never miss a critical renewal again.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        items(
            listOf(
                "Track subscriptions, insurance, visas, MOT, and utilities",
                "Get smart reminders before costly auto-renewals",
                "Store important documents and share with household members"
            )
        ) { benefit ->
            ElevatedCard(shape = RoundedCornerShape(18.dp), elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)) {
                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(benefit)
                }
            }
        }
        item { Spacer(Modifier.height(12.dp)) }
        item { PrimaryButton("Get started", onClick = {}) }
        item { Text("Already have an account? Log in", color = MaterialTheme.colorScheme.primary, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth()) }
    }
}

@Composable
fun LoginSignUpScreen() {
    var isSignUp by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = { TextButton(onClick = { showDialog = false }) { Text("Close") } },
            title = { Text("Prototype") },
            text = { Text("Auth flow is represented as production-style UI only.") }
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(if (isSignUp) "Create your account" else "Welcome back", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("Secure sign in with encrypted credential storage", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item { OutlinedTextField(value = "", onValueChange = {}, label = { Text("Email") }, modifier = Modifier.fillMaxWidth(), singleLine = true) }
        item { OutlinedTextField(value = "", onValueChange = {}, label = { Text("Password") }, modifier = Modifier.fillMaxWidth(), singleLine = true) }
        if (isSignUp) {
            item { OutlinedTextField(value = "", onValueChange = {}, label = { Text("Mobile number") }, modifier = Modifier.fillMaxWidth(), singleLine = true) }
        }
        item { PrimaryButton(if (isSignUp) "Create account" else "Log in", onClick = { showDialog = true }) }
        item {
            TextButton(onClick = { isSignUp = !isSignUp }, modifier = Modifier.fillMaxWidth()) {
                Text(if (isSignUp) "Have an account? Log in" else "New here? Create account")
            }
        }
    }
}

@Composable
fun CategorySelectionScreen() {
    val categories = listOf("Insurance", "Utilities", "Subscriptions", "Visa", "MOT", "Mortgage", "Warranties", "Council Tax")
    val selected = remember { mutableStateOf(setOf("Insurance", "Utilities", "Visa")) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Select what you want RenewalGuard to track", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))
        LazyVerticalGrid(columns = GridCells.Fixed(2), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(categories) { category ->
                FilterChip(
                    selected = category in selected.value,
                    onClick = {
                        selected.value = if (category in selected.value) selected.value - category else selected.value + category
                    },
                    label = { Text(category) },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        PrimaryButton("Continue", onClick = {})
    }
}

@Composable
fun ReminderSetupScreen() {
    var pushEnabled by remember { mutableStateOf(true) }
    var emailEnabled by remember { mutableStateOf(true) }
    var weeklyDigest by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("Smart reminder setup", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold) }
        item {
            ElevatedCard(shape = RoundedCornerShape(16.dp)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    ReminderToggleRow("Push notifications", pushEnabled) { pushEnabled = it }
                    ReminderToggleRow("Email reminders", emailEnabled) { emailEnabled = it }
                    ReminderToggleRow("Weekly digest", weeklyDigest) { weeklyDigest = it }
                }
            }
        }
        item {
            ElevatedCard(shape = RoundedCornerShape(16.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Lead time", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Default reminders at 60, 30, and 7 days before renewal.")
                }
            }
        }
        item { PrimaryButton("Save preferences", onClick = {}) }
    }
}

@Composable
fun ReminderToggleRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
fun UpcomingRenewalsListScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { SectionHeader("Renewing soon", "Sort by priority") {} }
        items(sampleRenewals + sampleRenewals.take(2)) { item ->
            RenewalCard(item)
        }
    }
}

@Composable
fun RenewalCalendarScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ElevatedCard(shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("June 2026", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text("4 critical renewals this month", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(10.dp))
                    MiniBarChart(values = listOf(20f, 36f, 22f, 40f, 28f, 16f), labels = listOf("W1", "W2", "W3", "W4", "W5", "W6"))
                }
            }
        }
        item { TimelineCard("18 Jun", "Car Insurance renewal", 18) }
        item { TimelineCard("12 Jul", "Broadband annual contract", 42) }
        item { TimelineCard("03 Feb 2027", "Visa extension check", 240) }
    }
}

@Composable
fun AddRenewalFormScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item { OutlinedTextField(value = "Car Insurance", onValueChange = {}, label = { Text("Renewal name") }, modifier = Modifier.fillMaxWidth()) }
        item { OutlinedTextField(value = "Aviva", onValueChange = {}, label = { Text("Provider") }, modifier = Modifier.fillMaxWidth()) }
        item { OutlinedTextField(value = "18 Jun 2026", onValueChange = {}, label = { Text("Renewal date") }, modifier = Modifier.fillMaxWidth()) }
        item { OutlinedTextField(value = "£640/year", onValueChange = {}, label = { Text("Current cost") }, modifier = Modifier.fillMaxWidth()) }
        item { OutlinedTextField(value = "Insurance", onValueChange = {}, label = { Text("Category") }, modifier = Modifier.fillMaxWidth()) }
        item {
            ElevatedCard(shape = RoundedCornerShape(16.dp), colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFFF5F7FF))) {
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.UploadFile, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("Attach policy document")
                }
            }
        }
        item { PrimaryButton("Save renewal", onClick = {}) }
    }
}

@Composable
fun RenewalDetailScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ElevatedCard(shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Car Insurance", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text("Aviva • Policy ending 18 Jun 2026")
                    PriorityBadge(RenewalPriority.High)
                    Text("Current premium: £640/year")
                }
            }
        }
        item { SectionHeader("Action timeline") }
        item { TimelineCard("60-day alert", "Review market quotes", 60) }
        item { TimelineCard("30-day alert", "Start switching process", 30) }
        item { TimelineCard("7-day alert", "Confirm renewal decision", 7) }
        item { PrimaryButton("Compare prices", onClick = {}) }
    }
}

@Composable
fun CostIncreaseInsightScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ElevatedCard(shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Cost increase insights", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text("Projected increase across renewals", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    MiniBarChart(values = listOf(8f, 11f, 5f, 13f, 9f), labels = listOf("Car", "Broadband", "Energy", "Mortgage", "Mobile"))
                    Text("Potential avoidable spend: £420", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                }
            }
        }
        item {
            ElevatedCard(shape = RoundedCornerShape(16.dp), colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFFEFF3FF))) {
                Text("Alert: Car insurance premiums in your area rose 11% year-over-year.", modifier = Modifier.padding(14.dp), color = Color(0xFF153A78))
            }
        }
    }
}

@Composable
fun SmartChecklistScreen() {
    val tasks = listOf(
        "Download latest policy document",
        "Collect 3 comparison quotes",
        "Confirm no-claims certificate",
        "Check excess and add-ons",
        "Schedule cancellation date"
    )
    val progress = 0.6f

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            ElevatedCard(shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Smart checklist", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth(), strokeCap = StrokeCap.Round)
                    Text("3 of 5 tasks completed")
                }
            }
        }
        items(tasks) { task ->
            ElevatedCard(shape = RoundedCornerShape(14.dp)) {
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(10.dp))
                    Text(task)
                }
            }
        }
    }
}

@Composable
fun AlertsCentreScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ElevatedCard(shape = RoundedCornerShape(18.dp), colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFFFFF4F4))) {
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Warning, contentDescription = null, tint = Color(0xFFB3261E))
                    Spacer(Modifier.width(10.dp))
                    Text("Car insurance renews in 18 days", color = Color(0xFF8C1D18))
                }
            }
        }
        item {
            ElevatedCard(shape = RoundedCornerShape(18.dp), colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFFEFF3FF))) {
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Notifications, contentDescription = null, tint = Color(0xFF1E4D9A))
                    Spacer(Modifier.width(10.dp))
                    Text("Broadband contract renews in 42 days", color = Color(0xFF153A78))
                }
            }
        }
        item {
            ElevatedCard(shape = RoundedCornerShape(18.dp)) {
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Event, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(10.dp))
                    Text("Visa renewal horizon reached: 8 months")
                }
            }
        }
    }
}

@Composable
fun NotificationPreviewScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text("Notification preview", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("How alerts appear on Android", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        items(
            listOf(
                "Car Insurance renews in 18 days. Compare now to avoid a higher premium.",
                "Broadband renews in 42 days. Set negotiation reminder?",
                "Upload visa supporting documents to avoid deadline stress."
            )
        ) { msg ->
            ElevatedCard(shape = RoundedCornerShape(16.dp)) {
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Notifications, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(10.dp))
                    Text(msg)
                }
            }
        }
    }
}

@Composable
fun DocumentVaultScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ElevatedCard(shape = RoundedCornerShape(20.dp), colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFFF5F7FF))) {
                Row(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Lock, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("Secure document vault", fontWeight = FontWeight.SemiBold)
                        Text("Encrypted cloud backup enabled", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
        items(
            listOf(
                "Car Insurance Policy.pdf",
                "BT Broadband Contract.pdf",
                "Visa Renewal Checklist.pdf"
            )
        ) { doc ->
            ElevatedCard(shape = RoundedCornerShape(16.dp)) {
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Description, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(10.dp))
                    Text(doc)
                }
            }
        }
        item { PrimaryButton("Upload document", onClick = {}) }
    }
}

@Composable
fun HouseholdFamilyManagementScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Household management", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Share renewals with trusted family members", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        items(
            listOf("You (Owner)", "Ravi (Partner)", "Asha (Parent)")
        ) { member ->
            ElevatedCard(shape = RoundedCornerShape(16.dp)) {
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.FamilyRestroom, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(10.dp))
                    Text(member)
                }
            }
        }
        item { PrimaryButton("Invite member", onClick = {}) }
    }
}

@Composable
fun VisaRenewalTrackerScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ElevatedCard(shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("UK Visa renewal tracker", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text("Renews in 8 months", color = MaterialTheme.colorScheme.primary)
                    LinearProgressIndicator(progress = { 0.33f }, modifier = Modifier.fillMaxWidth())
                    Text("Document readiness: 33%")
                }
            }
        }
        item { TimelineCard("Today", "Check passport validity", 0) }
        item { TimelineCard("+3 months", "Collect proof of address", 90) }
        item { TimelineCard("+6 months", "Submit extension application", 180) }
    }
}

@Composable
fun SavingsTrackerScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ElevatedCard(shape = RoundedCornerShape(20.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Savings tracker", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text("YTD avoidable renewal spend", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("£420", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    MiniBarChart(values = listOf(30f, 55f, 80f, 120f, 160f, 210f), labels = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun"))
                }
            }
        }
        item {
            ElevatedCard(shape = RoundedCornerShape(16.dp), colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFFEFF3FF))) {
                Text("You are on track to save ~£780 this year.", modifier = Modifier.padding(14.dp), color = Color(0xFF153A78))
            }
        }
    }
}

@Composable
fun SubscriptionPlansScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { Text("Choose your plan", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold) }
        item {
            PricingCard("Starter", "£0", "Track up to 5 renewals", highlighted = false)
        }
        item {
            PricingCard("Premium", "£5.99/mo", "Unlimited renewals, household sharing, smart insights", highlighted = true)
        }
        item {
            PricingCard("Family", "£9.99/mo", "Up to 5 members with shared vault", highlighted = false)
        }
    }
}

@Composable
fun PricingCard(name: String, price: String, value: String, highlighted: Boolean) {
    ElevatedCard(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = if (highlighted) Color(0xFFEFF3FF) else MaterialTheme.colorScheme.surface
        )
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.CreditCard, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.width(8.dp))
                Text(name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            Text(price, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            Text(value)
            if (highlighted) {
                Text("Most popular", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
            }
            PrimaryButton("Select plan", onClick = {})
        }
    }
}

@Composable
fun ProfileSettingsScreen() {
    var biometrics by remember { mutableStateOf(true) }
    var reminders by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ElevatedCard(shape = RoundedCornerShape(20.dp)) {
                Row(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.AccountCircle, contentDescription = null, modifier = Modifier.size(40.dp), tint = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text("Akshara Patel", fontWeight = FontWeight.Bold)
                        Text("akshara@email.com", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
        item {
            ElevatedCard(shape = RoundedCornerShape(16.dp)) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    ReminderToggleRow("Biometric unlock", biometrics) { biometrics = it }
                    ReminderToggleRow("Renewal reminders", reminders) { reminders = it }
                }
            }
        }
        item {
            QuickActionCard("Manage plan", "Upgrade, downgrade, billing", Icons.Outlined.CreditCard, onClick = {})
        }
        item {
            QuickActionCard("Security settings", "Change passcode and trusted devices", Icons.Outlined.Settings, onClick = {})
        }
    }
}

@Composable
fun EmptyStateScreens() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ElevatedCard(shape = RoundedCornerShape(20.dp)) {
                EmptyState(
                    title = "No renewals yet",
                    message = "Add your first renewal to start smart reminders and savings insights.",
                    icon = Icons.Outlined.Event,
                    actionLabel = "Add renewal"
                )
            }
        }
        item {
            ElevatedCard(shape = RoundedCornerShape(20.dp)) {
                EmptyState(
                    title = "Vault is empty",
                    message = "Upload policies, invoices, and IDs for faster renewal processing.",
                    icon = Icons.Outlined.Folder,
                    actionLabel = "Upload document"
                )
            }
        }
    }
}

@Composable
fun ErrorStateScreens() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            ElevatedCard(shape = RoundedCornerShape(16.dp), colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFFFFF4F4))) {
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.ErrorOutline, contentDescription = null, tint = Color(0xFFB3261E))
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text("Sync issue", color = Color(0xFF8C1D18), fontWeight = FontWeight.SemiBold)
                        Text("We couldn't refresh your latest renewal data.", color = Color(0xFF8C1D18))
                    }
                }
            }
        }
        item {
            PrimaryButton("Retry sync", onClick = {})
        }
        item {
            ElevatedCard(shape = RoundedCornerShape(16.dp), colors = CardDefaults.elevatedCardColors(containerColor = Color(0xFFFFFBF2))) {
                Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Warning, contentDescription = null, tint = Color(0xFF8E6A00))
                    Spacer(Modifier.width(10.dp))
                    Text("Document upload interrupted. Tap to resume.", color = Color(0xFF5F4700))
                }
            }
        }
    }
}

@Composable
fun MiniBarChart(values: List<Float>, labels: List<String>) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Bottom
        ) {
            val max = values.maxOrNull()?.takeIf { it > 0f } ?: 1f
            values.forEach { value ->
                val normalized = (value / max).coerceIn(0.12f, 1f)
                Box(
                    modifier = Modifier
                        .width(22.dp)
                        .height((100f * normalized).dp)
                        .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.82f))
                )
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            labels.forEach { label ->
                Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
fun ShowcaseScreenContent(screen: ShowcaseScreen) {
    when (screen) {
        ShowcaseScreen.Splash -> SplashScreen()
        ShowcaseScreen.Welcome -> WelcomeOnboardingScreen()
        ShowcaseScreen.Auth -> LoginSignUpScreen()
        ShowcaseScreen.Categories -> CategorySelectionScreen()
        ShowcaseScreen.ReminderSetup -> ReminderSetupScreen()
        ShowcaseScreen.HomeDashboard -> HomeDashboardScreen(onScreenSelected = {})
        ShowcaseScreen.UpcomingRenewals -> UpcomingRenewalsListScreen()
        ShowcaseScreen.Calendar -> RenewalCalendarScreen()
        ShowcaseScreen.AddRenewal -> AddRenewalFormScreen()
        ShowcaseScreen.RenewalDetail -> RenewalDetailScreen()
        ShowcaseScreen.CostInsight -> CostIncreaseInsightScreen()
        ShowcaseScreen.Checklist -> SmartChecklistScreen()
        ShowcaseScreen.AlertsCentre -> AlertsCentreScreen()
        ShowcaseScreen.NotificationPreview -> NotificationPreviewScreen()
        ShowcaseScreen.DocumentVault -> DocumentVaultScreen()
        ShowcaseScreen.Household -> HouseholdFamilyManagementScreen()
        ShowcaseScreen.VisaTracker -> VisaRenewalTrackerScreen()
        ShowcaseScreen.SavingsTracker -> SavingsTrackerScreen()
        ShowcaseScreen.SubscriptionPlans -> SubscriptionPlansScreen()
        ShowcaseScreen.ProfileSettings -> ProfileSettingsScreen()
        ShowcaseScreen.EmptyState -> EmptyStateScreens()
        ShowcaseScreen.ErrorState -> ErrorStateScreens()
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
fun RenewalGuardAppPreview() {
    RenewalGuardTheme {
        RenewalGuardApp()
    }
}

