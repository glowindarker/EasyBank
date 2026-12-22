package com.easybank.presentation.home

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.easybank.R
import com.easybank.domain.model.User
import com.easybank.presentation.components.EasyBankErrorText
import com.easybank.presentation.components.EasyBankText
import com.easybank.presentation.components.EasyBankTitle
import com.easybank.presentation.user.UserUiState

@Composable
fun HomeScreen(
    userUiState: UserUiState,
    onRetry: () -> Unit,
    onRefresh: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val homeUiState by viewModel.uiState.collectAsStateWithLifecycle()

    HomeContent(
        userUiState = userUiState,
        accounts = homeUiState.accounts,
        onRetry = onRetry,
        onRefresh = onRefresh
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeContent(
    userUiState: UserUiState,
    accounts: List<AccountUiItem>,
    onRetry: () -> Unit,
    onRefresh: () -> Unit
) {
    when {
        userUiState.isLoading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        userUiState.errorRes != null -> {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                EasyBankErrorText(
                    text = stringResource(userUiState.errorRes),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = onRetry) {
                    Text(text = stringResource(R.string.home_retry))
                }
            }
        }

        userUiState.user != null -> {
            PullToRefreshBox(
                isRefreshing = userUiState.isRefreshing,
                onRefresh = onRefresh,
                modifier = Modifier.fillMaxSize()
            ) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        UserSummaryCard(user = userUiState.user)
                    }

                    item {
                        Spacer(modifier = Modifier.height(8.dp))
                        EasyBankText(
                            text = stringResource(R.string.home_accounts_title),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.semantics { heading() }
                        )
                    }

                    items(
                        items = accounts,
                        key = { it.id }
                    ) { account ->
                        AccountSummaryCard(account = account)
                    }
                }
            }
        }
    }
}

@Composable
private fun UserSummaryCard(user: User) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            EasyBankTitle(
                text = stringResource(R.string.home_welcome, user.name),
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.semantics { heading() }
            )
            Spacer(modifier = Modifier.height(4.dp))
            EasyBankText(
                text = stringResource(R.string.home_username, user.username),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            EasyBankText(
                text = user.email,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

@Composable
private fun AccountSummaryCard(account: AccountUiItem) {
    val accountTitle = stringResource(account.titleRes)
    val cardDescription = "$accountTitle, ${account.maskedNumber}, ${account.balance}"

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .semantics(mergeDescendants = true) {
                contentDescription = cardDescription
            },
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                EasyBankText(
                    text = accountTitle,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(4.dp))
                EasyBankText(
                    text = account.maskedNumber,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                EasyBankText(
                    text = account.balance,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(2.dp))
                EasyBankText(
                    text = stringResource(R.string.home_available_balance),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview
@Composable
private fun HomeContentPreview() {
    HomeContent(
        userUiState = UserUiState(
            isLoading = false,
            user = User(
                id = 1,
                name = "ABC",
                username = "Qwerty",
                email = "abc@gmail.com",
                companyName = "Company",
                website = "Website",
                phone = "1234567890",
                city = "city"
            )
        ),
        accounts = listOf(
            AccountUiItem(
                id = "current",
                titleRes = R.string.home_account_current,
                maskedNumber = "**** 1234",
                balance = "£5,250.00"
            ),
            AccountUiItem(
                id = "savings",
                titleRes = R.string.home_account_savings,
                maskedNumber = "**** 5678",
                balance = "£12,750.00"
            ),
            AccountUiItem(
                id = "credit card",
                titleRes = R.string.home_account_credit_card,
                maskedNumber = "**** 9012",
                balance = "£1,200.00"
            )
        ),
        onRetry = {},
        onRefresh = {}
    )
}
