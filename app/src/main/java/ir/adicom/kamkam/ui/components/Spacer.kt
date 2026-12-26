package ir.adicom.kamkam.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MySpacer {
    companion object {
        @Composable
        fun vertical(height: Int) = Spacer(modifier = Modifier.height(height.dp))

        @Composable
        fun horizontal(width: Int) = Spacer(modifier = Modifier.width(width.dp))
    }
}