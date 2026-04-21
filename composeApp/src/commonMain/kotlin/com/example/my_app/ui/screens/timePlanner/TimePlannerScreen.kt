package com.example.my_app.ui.screens.timePlanner

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.my_app.TimeZoneHelper
import com.example.my_app.TimeZoneHelperImpl
import com.example.my_app.ui.components.PlatformDialog

// ==========================================
// home screen with navigation
// ==========================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimePlannerScreen(
    onOpenMainNavigation: () -> Unit
) {
    val helper = remember { TimeZoneHelperImpl() }
    val selectedZones = remember { mutableStateListOf<String>() }
    var currentTab by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Світовий час") },
                actions = {
                    IconButton(onClick = onOpenMainNavigation) {
                        Icon(Icons.Default.Menu, contentDescription = "Всі модулі")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = currentTab == 0,
                    onClick = { currentTab = 0 },
                    icon = { Icon(Icons.Default.List, contentDescription = "Zones") },
                    label = { Text("Time zones") }
                )
                NavigationBarItem(
                    selected = currentTab == 1,
                    onClick = { currentTab = 1 },
                    icon = { Icon(Icons.Default.DateRange, contentDescription = "Meeting") },
                    label = { Text("Meeting") }
                )
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
            if (currentTab == 0) {
                TimeZonesPage(helper, selectedZones)
            } else {
                MeetingSearchPage(helper, selectedZones)
            }
        }
    }
}
// ==========================================
// time zones
// ==========================================
@Composable
fun TimeZonesPage(helper: TimeZoneHelper, selectedZones: MutableList<String>) {
    var showAddDialog by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = "Add zone")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {

            // user info card
            Card(
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                colors = CardDefaults   .cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Your time zone", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    Text(helper.currentTimeZone(), fontSize = 18.sp)
                    Text("${helper.getDate(helper.currentTimeZone())} - ${helper.currentTime()}")
                }
            }

            Text("Selected time zones:", fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 8.dp))

            if (selectedZones.isEmpty()) {
                Text("The list is empty. Press + to add.", color = MaterialTheme.colorScheme.secondary)
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(selectedZones) { zone ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.padding(16.dp).fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(zone, fontWeight = FontWeight.Bold)
                                    Text(helper.getDate(zone))
                                }
                                Text(helper.getTime(zone), fontSize = 20.sp, fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AddZoneDialog(
            helper = helper,
            onDismiss = { showAddDialog = false },
            onZoneSelected = { newZone ->
                if (!selectedZones.contains(newZone)) {
                    selectedZones.add(newZone)
                }
                showAddDialog = false
            }
        )
    }
}

// ==========================================
// search for a meeting time
// ==========================================
@Composable
fun MeetingSearchPage(helper: TimeZoneHelper, selectedZones: List<String>) {
    var startHour by remember { mutableIntStateOf(8) }
    var endHour by remember { mutableIntStateOf(18) }

    var showResultDialog by remember { mutableStateOf(false) }
    var searchResults by remember { mutableStateOf<List<Int>>(emptyList()) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Find time for a meeting", style = MaterialTheme.typography.titleLarge)

        Text("Select an interval (in your time):")

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            HourPicker("Start", startHour) { startHour = it }
            HourPicker("End", endHour) { endHour = it }
        }

        Button(
            onClick = {
                searchResults = helper.search(startHour, endHour, selectedZones)
                showResultDialog = true
            },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        ) {
            Icon(Icons.Default.Search, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Search")
        }

        if (selectedZones.isEmpty()) {
            Text("⚠️ Attention: You have not added any time zones to search. Add them on the first tab.", color = MaterialTheme.colorScheme.error)
        }
    }

    if (showResultDialog) {
        ResultDialog(
            results = searchResults,
            onDismiss = { showResultDialog = false }
        )
    }
}

// custom element for selecting the time
@Composable
fun HourPicker(label: String, selectedHour: Int, onHourSelected: (Int) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        OutlinedButton(onClick = { expanded = true }) {
            Text("$label: $selectedHour:00")
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            for (hour in 0..23) {
                DropdownMenuItem(
                    text = { Text(if (hour < 10) "0$hour:00" else "$hour:00") },
                    onClick = {
                        onHourSelected(hour)
                        expanded = false
                    }
                )
            }
        }
    }
}

// ==========================================
// Dialogs
// ==========================================

// time zone choosing dialog
@Composable
fun AddZoneDialog(helper: TimeZoneHelper, onDismiss: () -> Unit, onZoneSelected: (String) -> Unit) {
    val allZones = remember { helper.getTimeZoneStrings() }

    PlatformDialog(
        onDismissRequest = onDismiss,
        title = "Choose time zone"
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Список зон
            LazyColumn(modifier = Modifier.weight(1f, fill = false)) {
                items(allZones) { zone ->
                    Text(
                        text = zone,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onZoneSelected(zone) }
                            .padding(vertical = 12.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onDismiss) { Text("Cancel") }
            }
        }
    }
}

// search results dialog
@Composable
fun ResultDialog(results: List<Int>, onDismiss: () -> Unit) {
    PlatformDialog(
        onDismissRequest = onDismiss,
        title = "Search results"
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            if (results.isEmpty()) {
                Text("Unfortunately, there is no convenient time for all selected zones in the specified interval.")
            } else {
                val timesString = results.joinToString(", ") { if (it < 10) "0$it:00" else "$it:00" }
                Text("Convinient time for a meeting:\n\n$timesString")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Button(onClick = onDismiss) { Text("ОК") }
            }
        }
    }
}