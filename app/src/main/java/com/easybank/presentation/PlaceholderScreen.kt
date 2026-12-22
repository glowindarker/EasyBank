package com.easybank.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.easybank.R
import com.easybank.presentation.components.EasyBankText
import com.easybank.presentation.components.EasyBankTitle

@Composable
fun ComingSoonScreen(
    name: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        EasyBankTitle(text = name)
        Spacer(modifier = Modifier.height(8.dp))
        EasyBankText(
            text = stringResource(R.string.coming_soon),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
