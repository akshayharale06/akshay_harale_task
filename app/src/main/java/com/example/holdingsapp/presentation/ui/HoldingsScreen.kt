package com.example.holdingsapp.presentation.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.holdingsapp.R
import com.example.holdingsapp.presentation.viewmodel.HoldingsViewModel
import java.text.DecimalFormat
import java.text.NumberFormat

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HoldingsScreen(
    viewModel: HoldingsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.background_white))
    ) {
        TopAppBar(
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_account),
                        contentDescription = "Profile",
                        modifier = Modifier.size(24.dp),
                        colorFilter = ColorFilter.tint(colorResource(R.color.text_white))
                    )
                    Text(
                        "Portfolio",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = colorResource(R.color.text_white)
                    )
                }
            },
            actions = {
                IconButton(onClick = { viewModel.showFeatureUnderDevelopment() }) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_swap),
                        contentDescription = "Sort",
                        modifier = Modifier.size(24.dp),
                        colorFilter = ColorFilter.tint(colorResource(R.color.text_white))
                    )
                }
                IconButton(onClick = { viewModel.showFeatureUnderDevelopment() }) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = colorResource(R.color.text_white)
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = colorResource(R.color.primary_blue),
                titleContentColor = colorResource(R.color.text_white),
                actionIconContentColor = colorResource(R.color.text_white)
            )
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(colorResource(R.color.background_white))
        ) {
            TabItem(
                text = "POSITIONS",
                isSelected = false,
                modifier = Modifier.weight(1f),
                onClick = { 
                    viewModel.showFeatureUnderDevelopment()
                }
            )
            TabItem(
                text = "HOLDINGS",
                isSelected = true,
                modifier = Modifier.weight(1f),
                onClick = { /* Already on HOLDINGS */ }
            )
        }

        when {
            uiState.isLoading && uiState.holdings.isEmpty() -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            uiState.error != null && uiState.holdings.isEmpty() -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = uiState.error ?: "Error occurred",
                            color = MaterialTheme.colorScheme.error
                        )
                        Button(onClick = { viewModel.refreshHoldings() }) {
                            Text("Retry")
                        }
                    }
                }
            }
            else -> {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    if (uiState.holdings.isEmpty()) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(32.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = "No holdings available",
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                    )
                                    if (uiState.error != null) {
                                        Text(
                                            text = uiState.error!!,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.error
                                        )
                                    }
                                    Button(onClick = { viewModel.refreshHoldings() }) {
                                        Text("Refresh")
                                    }
                                }
                            }
                        }
                    } else {
                        itemsIndexed(uiState.holdings) { index, holding ->
                            HoldingItemCard(holding = holding)
                            if (index < uiState.holdings.size - 1) {
                                Divider(
                                    modifier = Modifier.padding(horizontal = 16.dp),
                                    color = colorResource(R.color.divider_grey_alpha),
                                    thickness = 1.dp
                                )
                            }
                        }
                    }
                }
            }
        }

        PortfolioSummaryCard(
            summary = uiState.portfolioSummary,
            isExpanded = uiState.isSummaryExpanded,
            onExpandClick = { viewModel.toggleSummaryExpanded() }
        )

        Divider(
            color = colorResource(R.color.divider_light_grey),
            thickness = 1.dp,
            modifier = Modifier.padding(horizontal = 0.dp)
        )

        BottomNavigationBar(
            onWatchlistClick = { viewModel.showFeatureUnderDevelopment() },
            onOrdersClick = { viewModel.showFeatureUnderDevelopment() },
            onPortfolioClick = { /* Already on Portfolio */ },
            onFundsClick = { viewModel.showFeatureUnderDevelopment() },
            onInvestClick = { viewModel.showFeatureUnderDevelopment() }
        )
    }
}

@Composable
fun TabItem(
    text: String,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .clickable { onClick() }
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            color = if (isSelected) colorResource(R.color.primary_blue) else colorResource(R.color.text_grey),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
        if (isSelected) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .background(colorResource(R.color.primary_blue), RoundedCornerShape(2.dp))
            )
        }
    }
}

@Composable
fun PortfolioSummaryCard(
    summary: com.example.holdingsapp.domain.model.PortfolioSummary?,
    isExpanded: Boolean,
    onExpandClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = colorResource(R.color.background_light_grey),
        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
        shadowElevation = 0.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            if (summary != null) {
                if (!isExpanded) {
                    ProfitLossRowWithIcon(
                        summary = summary,
                        isExpanded = isExpanded,
                        onExpandClick = onExpandClick
                    )
                } else {
                    SummaryRow(
                        label = "Current value*",
                        value = formatCurrency(summary.currentValue)
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    SummaryRow(
                        label = "Total investment*",
                        value = formatCurrency(summary.totalInvestment)
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    SummaryRow(
                        label = "Today's Profit & Loss*",
                        value = formatCurrency(summary.todayPnl),
                        valueColor = if (summary.todayPnl >= 0) colorResource(R.color.profit_green) else colorResource(R.color.loss_red)
                    )
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    Divider(
                        color = colorResource(R.color.divider_light_grey),
                        thickness = 1.dp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    ProfitLossRowWithIcon(
                        summary = summary,
                        isExpanded = isExpanded,
                        onExpandClick = onExpandClick
                    )
                }
            }
        }
    }
}

@Composable
fun ProfitLossRowWithIcon(
    summary: com.example.holdingsapp.domain.model.PortfolioSummary,
    isExpanded: Boolean,
    onExpandClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onExpandClick() },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Profit & Loss*",
                style = MaterialTheme.typography.bodyLarge,
                fontSize = 14.sp,
                color = colorResource(R.color.text_medium_grey)
            )
            Icon(
                imageVector = if (isExpanded) {
                    Icons.Default.ExpandMore
                } else {
                    Icons.Default.ExpandLess
                },
                contentDescription = if (isExpanded) "Collapse" else "Expand",
                modifier = Modifier.size(20.dp),
                tint = colorResource(R.color.text_medium_grey)
            )
        }
        
        Text(
            text = "${formatCurrency(summary.totalPnl)} (${formatPercentage(summary.totalPnlPercentage)})",
            style = MaterialTheme.typography.bodyLarge,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = if (summary.totalPnl >= 0) colorResource(R.color.profit_green) else colorResource(R.color.loss_red)
        )
    }
}

@Composable
fun SummaryRow(
    label: String,
    value: String,
    valueColor: Color = colorResource(R.color.text_dark_grey)
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            fontSize = 14.sp,
            color = colorResource(R.color.text_medium_grey)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = valueColor
        )
    }
}

@Composable
fun HoldingItemCard(holding: com.example.holdingsapp.domain.model.Holding) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(colorResource(R.color.background_white))
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = holding.symbol,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = colorResource(R.color.text_black)
                )
                Text(
                    text = "LTP: ${formatCurrency(holding.ltp)}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = colorResource(R.color.text_black)
                )
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "NET QTY: ${holding.quantity}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 14.sp,
                    color = colorResource(R.color.text_grey)
                )
                Text(
                    text = "P&L: ${formatCurrency(holding.totalPnl)}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (holding.totalPnl >= 0) colorResource(R.color.profit_green) else colorResource(R.color.loss_red)
                )
            }
        }
    }
}

@Composable
fun BottomNavigationBar(
    onWatchlistClick: () -> Unit,
    onOrdersClick: () -> Unit,
    onPortfolioClick: () -> Unit,
    onFundsClick: () -> Unit,
    onInvestClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = colorResource(R.color.background_light_grey),
        shadowElevation = 0.dp
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomNavItem(
                label = "Watchlist",
                iconResId = R.drawable.ic_watchlist,
                onClick = onWatchlistClick,
                isSelected = false,
                modifier = Modifier.weight(1f)
            )
            BottomNavItem(
                label = "Orders",
                iconResId = R.drawable.ic_orders,
                onClick = onOrdersClick,
                isSelected = false,
                modifier = Modifier.weight(1f)
            )
            BottomNavItem(
                label = "Portfolio",
                iconResId = R.drawable.ic_portfolio,
                onClick = onPortfolioClick,
                isSelected = true,
                modifier = Modifier.weight(1f)
            )
            BottomNavItem(
                label = "Funds",
                iconResId = R.drawable.ic_funds,
                onClick = onFundsClick,
                isSelected = false,
                modifier = Modifier.weight(1f)
            )
            BottomNavItem(
                label = "Invest",
                iconResId = R.drawable.ic_invest,
                onClick = onInvestClick,
                isSelected = false,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun BottomNavItem(
    label: String,
    iconResId: Int,
    onClick: () -> Unit,
    isSelected: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clickable { onClick() }
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (isSelected) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .background(colorResource(R.color.primary_blue), RoundedCornerShape(bottomStart = 2.dp, bottomEnd = 2.dp))
            )
        }
        
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Image(
                painter = painterResource(id = iconResId),
                contentDescription = label,
                modifier = Modifier.size(24.dp),
                colorFilter = ColorFilter.tint(
                    if (isSelected) colorResource(R.color.primary_blue) else colorResource(R.color.text_medium_grey)
                )
            )
            Text(
                text = label,
                fontSize = 10.sp,
                color = if (isSelected) colorResource(R.color.primary_blue) else colorResource(R.color.text_medium_grey),
                fontWeight = FontWeight.Normal
            )
        }
    }
}

fun formatCurrency(amount: Double): String {
    val formatter = NumberFormat.getNumberInstance(java.util.Locale("en", "IN"))
    formatter.maximumFractionDigits = 2
    formatter.minimumFractionDigits = 2
    val formatted = formatter.format(amount)
    return "₹$formatted"
}

fun formatPercentage(percentage: Double): String {
    val formatter = DecimalFormat("#.##")
    val sign = if (percentage >= 0) "+" else ""
    return "$sign${formatter.format(percentage)}%"
}
