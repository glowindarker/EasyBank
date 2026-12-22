package com.easybank.presentation.profile

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.easybank.R
import com.easybank.domain.model.User
import com.easybank.presentation.components.EasyBankErrorText
import com.easybank.presentation.components.EasyBankText
import com.easybank.presentation.components.EasyBankTitle
import com.easybank.presentation.user.UserUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    userUiState: UserUiState,
    onRetry: () -> Unit,
    onRefresh: () -> Unit,
    onLogout: () -> Unit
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
                Spacer(modifier = Modifier.height(12.dp))
                LogoutButton(onLogout = onLogout)
            }
        }

        userUiState.user != null -> {
            PullToRefreshBox(
                isRefreshing = userUiState.isRefreshing,
                onRefresh = onRefresh,
                modifier = Modifier.fillMaxSize()
            ) {
                ProfileContent(
                    user = userUiState.user,
                    onLogout = onLogout
                )
            }
        }
    }
}

@Composable
private fun ProfileContent(
    user: User,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Outlined.Person,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(72.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        EasyBankTitle(
            text = user.name,
            modifier = Modifier.semantics { heading() }
        )

        Spacer(modifier = Modifier.height(4.dp))

        EasyBankText(
            text = user.username,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                ProfileInfoRow(labelRes = R.string.profile_email, value = user.email)

                if (user.phone.isNotBlank()) {
                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                    ProfileInfoRow(labelRes = R.string.profile_phone, value = user.phone)
                }

                if (user.city.isNotBlank()) {
                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                    ProfileInfoRow(labelRes = R.string.profile_city, value = user.city)
                }

                if (user.companyName.isNotBlank()) {
                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                    ProfileInfoRow(labelRes = R.string.profile_company, value = user.companyName)
                }

                if (user.website.isNotBlank()) {
                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                    ProfileInfoRow(labelRes = R.string.profile_website, value = user.website)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        LogoutButton(
            onLogout = onLogout,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun LogoutButton(
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onLogout,
        modifier = modifier.height(50.dp)
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Outlined.Logout,
            contentDescription = null
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = stringResource(R.string.profile_logout))
    }
}

@Composable
private fun ProfileInfoRow(
    @StringRes labelRes: Int,
    value: String
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        EasyBankText(
            text = stringResource(labelRes),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(2.dp))
        EasyBankText(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium
        )
    }
}

@Preview
@Composable
private fun ProfileContentPreview() {
    ProfileContent(
        user = User(
            id = 1,
            name = "ABC",
            username = "Qwerty",
            email = "abc@gmail.com",
            phone = "1234567890",
            website = "easybank.example",
            city = "London",
            companyName = "EasyBank"
        ),
        onLogout = {}
    )
}
