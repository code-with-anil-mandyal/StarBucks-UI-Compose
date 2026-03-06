package com.starbucksuicompose.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.starbucksuicompose.R
import com.starbucksuicompose.components.AppIcon
import com.starbucksuicompose.components.AppLogo
import com.starbucksuicompose.components.IconButtonComponent
import com.starbucksuicompose.ui.theme.Background
import com.starbucksuicompose.ui.theme.DarkGreen
import com.starbucksuicompose.ui.theme.Gray500
import com.starbucksuicompose.ui.theme.Gray_1
import com.starbucksuicompose.ui.theme.LightRed_1
import com.starbucksuicompose.ui.theme.TextColor

@Composable
fun ProductDetailsScreen(
    navHostController: NavHostController
){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ){
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            ProductHeader(
                onClick = {
                    navHostController.navigateUp()
                }
            )

            Spacer(Modifier.height(20.dp))

            LazyColumn(modifier = Modifier.fillMaxSize()){
                item {
                    ShowProductDetails()
                    ProductDescription()
                }

            }
        }

        ButtonComponent(
            modifier = Modifier
                .padding(20.dp)
                .align(Alignment.BottomCenter)
        )
    }
}

@Composable
fun ProductDescription(
    modifier: Modifier = Modifier
){
        Column(
            modifier = modifier
                .fillMaxWidth()
                .padding(vertical = 15.dp)
        ) {
            Text(
                text = stringResource(R.string.ceffee),
                style = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.W400,
                    color = DarkGreen
                )
            )

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = stringResource(id = R.string.chocolate_frappuccino),
                    style = TextStyle(
                        fontWeight = FontWeight.W500,
                        fontSize = 22.sp,
                        color = TextColor
                    ),
                    modifier = Modifier.weight(0.8f)
                )

                Row(
                    modifier = Modifier.weight(0.2f)
                ){
                    AppIcon(icon = R.drawable.star,
                        size = 20.dp,
                        modifier = Modifier
                            .align(
                                Alignment.CenterVertically
                            ))


                    Spacer(Modifier.width(5.dp))

                    Text(
                        text = stringResource(R.string._4_5),
                        style = TextStyle(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.W400,
                            color = Gray_1
                        )

                    )

                }
            }

            Spacer(Modifier.height(15.dp))

            Text(
                text = stringResource(R.string.lorem_ipsum_is_simply_dummy_text_of_the_printing_and_typesetting_industry_lorem_ipsum_has_been_the_industry_s_standard_dummy_text_ever_since_the_1500s),
                style = TextStyle(
                    fontWeight = FontWeight.W400,
                    fontSize = 18.sp,
                    color = Gray500
                )
            )

        }
}

@Composable
private fun ShowProductDetails(){

    var counter by remember{ mutableStateOf(0) }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(LightRed_1, RoundedCornerShape(14.dp)),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .padding(vertical = 20.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(painter = painterResource(id = R.drawable.image),
                    contentDescription = "",
                    modifier = Modifier.size(200.dp)
                )

                Spacer(Modifier.height(20.dp))
                Box(
                    modifier = Modifier
                        .background(Color.White, RoundedCornerShape(20.dp))
                ) {
                    Row {
                       IconButtonComponent(
                           icon = R.drawable.minus,
                           background = DarkGreen
                       ) {
                           if(counter > 0){

                               counter--
                           }
                       }

                        Spacer(Modifier.width(10.dp))

                        Text(
                            text = "$counter",
                            style = TextStyle(
                                fontWeight = FontWeight.W500,
                                fontSize = 25.sp,
                                color = TextColor
                            ),
                            modifier = Modifier.align(Alignment.CenterVertically)
                        )

                        Spacer(Modifier.width(10.dp))

                        IconButtonComponent(
                            icon = R.drawable.plus,
                            background = DarkGreen
                        ) {
                                counter++
                        }



                    }
                }
            }
        }
}

@Composable
private fun ButtonComponent(
    modifier: Modifier = Modifier
){
    Button(onClick = {},
        modifier = modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            contentColor = Color.White,
            containerColor = DarkGreen
        ),
        shape = RoundedCornerShape(37.dp),
        contentPadding = PaddingValues(vertical = 15.dp),
        elevation = ButtonDefaults.buttonElevation(0.dp)

    ) {
        Text(
            text = stringResource(R.string.add_to_bag),
            style = TextStyle(
                fontSize = 20.sp,
                fontWeight = FontWeight.W500
            )
        )
    }
}

@Composable
private fun ProductHeader(
    onClick: () -> Unit
){
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        IconButtonComponent(icon = R.drawable.back, onClick = {onClick()})
        AppLogo(size = 55.dp)
        IconButtonComponent(icon = R.drawable.love, onClick = {})
    }
}