package com.example.ui_component.component

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ui_component.R
import com.example.uicomponent.theme.AppTypography
import com.example.uicomponent.theme.BakgroundEditTextGrayColor
import com.example.uicomponent.theme.ButtonGreenColor
import com.example.uicomponent.theme.TextWhiteColor
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CardCourceUiComponent(
    textTitle: String,
    textDescription: String,
    prise: String,
    rate: String,
    startDate: String,
    hasLike: Boolean,
    onMoreClick: () -> Unit,
    onFavouritesClick: () -> Unit
){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(color = BakgroundEditTextGrayColor)

    ) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .heightIn(max = 114.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.picture1),
                contentDescription = null,
                contentScale = ContentScale.FillWidth,
                alignment = Alignment.TopCenter,
                modifier = Modifier
                    .fillMaxSize()

            )
            Button(
                onClick = onFavouritesClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = BakgroundEditTextGrayColor.copy(alpha = 0.3f)
                ),
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 8.dp, end = 8.dp)
                    .size(28.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .blur(0.16.dp)
            ) {
                Image(
                    painter = painterResource(
                        if (hasLike) R.drawable.ic_favorite_true
                        else R.drawable.ic_favorite
                    ),
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
            }

            Row(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(
                        start = 8.dp,
                        bottom = 8.dp
                    )
            ){
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(shape = RoundedCornerShape(12.dp))
                        .background(BakgroundEditTextGrayColor.copy(0.3f))
                        .blur(radius = 0.16.dp),

                    ){
                    Image(
                        painter = painterResource(R.drawable.star_rate),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(
                                start = 6.dp,
                                top = 4.dp,
                                bottom = 4.dp
                            )
                            .size(16.dp)
                    )

                    Text(
                        text = rate,
                        style = AppTypography.bodySmall,
                        color = TextWhiteColor,
                        modifier = Modifier
                            .padding(
                                start = 6.dp,
                                top = 4.dp,
                                bottom = 4.dp,
                                end = 6.dp
                            )
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .padding(start = 4.dp)
                        .clip(shape = RoundedCornerShape(12.dp))
                        .background(BakgroundEditTextGrayColor.copy(0.3f))
                        .blur(radius = 0.16.dp),
                ) {
                    val inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
                    val outputFormatter = DateTimeFormatter.ofPattern(
                        "d MMMM yyyy",
                        Locale("ru"))

                    val date = LocalDate.parse(startDate, inputFormatter)
                    val result = date.format(outputFormatter)

                    Text(
                        text = result,
                        style = AppTypography.bodySmall,
                        color = TextWhiteColor,
                        modifier = Modifier
                            .padding(
                                horizontal = 6.dp,
                                vertical = 4.dp
                            )
                    )
                }
            }
        }
        Column(
            modifier = Modifier.padding(all = 16.dp)
        ) {
            Text(
                text = textTitle,
                color = TextWhiteColor,
                style = AppTypography.bodyLarge,
            )
            Text(
                text = textDescription,
                color = TextWhiteColor.copy(alpha = 0.7f),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .padding(top = 12.dp)
            )
            Row(
                modifier = Modifier
                    .padding(top = 10.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = prise + " " + stringResource(R.string.ItemRub),
                    color = TextWhiteColor,
                    style = AppTypography.bodyLarge
                )

                TextButton(
                    onClick = onMoreClick,
                    contentPadding = PaddingValues(0.dp),
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = LocalContentColor.current
                    ),
                    modifier = Modifier.defaultMinSize(minWidth = 1.dp, minHeight = 1.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.TextMoreeButtonCard),
                            style = AppTypography.bodySmall,
                            color = ButtonGreenColor
                        )
                        Image(
                            painter = painterResource(R.drawable.more_button_icon),
                            contentDescription = null
                        )
                    }
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Preview
@Composable
fun prewCard(){
    CardCourceUiComponent(
        textTitle = "Java-разработчик с нуля",
        textDescription = "12312 1 123 q wefer e efref re e rfreferf erf eferfer123a adasd asdadas asdasdasd adasdas asdasdqwe qweeeq weqwe qwqwe  qweqwe q qwe",
        prise = "1000",
        rate = "3.1",
        startDate = "2024-09-10",
        hasLike = true,
        onMoreClick = {},
        onFavouritesClick = {}
    )
}