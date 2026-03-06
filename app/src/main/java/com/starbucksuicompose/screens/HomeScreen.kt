package com.starbucksuicompose.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.starbucksuicompose.Menu
import com.starbucksuicompose.R
import com.starbucksuicompose.components.AppIcon
import com.starbucksuicompose.components.AppLogo
import com.starbucksuicompose.components.IconButtonComponent
import com.starbucksuicompose.menuList
import com.starbucksuicompose.navigation.ScreenRoutes
import com.starbucksuicompose.ui.theme.Background
import com.starbucksuicompose.ui.theme.DarkGray_1
import com.starbucksuicompose.ui.theme.DarkGreen
import com.starbucksuicompose.ui.theme.Gray_1
import com.starbucksuicompose.ui.theme.LightRed_1
import com.starbucksuicompose.ui.theme.Red
import com.starbucksuicompose.ui.theme.TextColor

@Composable
fun HomeScreen(
    navHostController: NavHostController
){

    var search by remember { mutableStateOf("") }
    var selectedMenu by remember { mutableStateOf(1) }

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
            Header()

            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                item {
                    TextDescription()
                    Box(modifier = Modifier.padding(top = 20.dp)){
                        SearchBar(
                            text = search,
                            onValueChange = { search = it}
                        )
                        IconButtonComponent(
                            icon = R.drawable.filter,
                            background = DarkGreen,
                            tint = Color.White,
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .size(55.dp),
                            onClick = {

                            }
                        )
                    }

                    LazyRow(
                        modifier = Modifier.padding(top = 20.dp)
                    ) {
                        items(menuList, key = {it.id}) { menu ->
                            CustomChipScreen(
                                menu = menu,
                                selected = menu.id == selectedMenu
                            ) { data ->
                                selectedMenu = data

                            }
                        }
                    }
                    Popular {
                        navHostController.navigate(ScreenRoutes.ProductDetailsScreen.route)
                    }
                }

            }

        }

    }
}

@Composable
private fun Popular(
    onClick: () -> Unit
){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween

        ) {
            Text(
                text = stringResource(R.string.popular),
                style = TextStyle(
                    fontSize = 22.sp,
                    fontWeight = FontWeight.W500,
                    color = TextColor
                )
            )


            Text(
                text = stringResource(R.string.see_all),
                style = TextStyle(
                    fontSize = 22.sp,
                    fontWeight = FontWeight.W500,
                    color = DarkGreen
                )
            )


        }

        Spacer(Modifier.height(10.dp))
        LazyRow{
            items(5){
                ItemCard {
                    onClick()
                }
            }
        }
    }
}

@Composable
fun ItemCard(
    onClick: () -> Unit
) {
    var selected = rememberSaveable{ mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .width(220.dp)
            .padding(end = 15.dp)
            .clickable { onClick() }
    ) {
        Column {
            Box(
                modifier = Modifier
                    .background(
                        LightRed_1, RoundedCornerShape(
                            bottomEnd = 14.dp,
                            bottomStart = 14.dp
                        )
                    )
                    .fillMaxWidth()
                    .height(200.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.image),
                    contentDescription = "",
                    modifier = Modifier.size(180.dp))
            }

            Column(
              modifier = Modifier.padding(15.dp)
            ) {
                Text(
                    text = stringResource(R.string.chocolate_frappuccino),
                    style = TextStyle(
                        color = TextColor,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.W500
                    )
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween

                ) {
                    Text(
                        text = stringResource(R.string._20_00),
                        style = TextStyle(
                            color = DarkGreen,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.W400
                        )
                    )

                   IconButton(
                       onClick = {
                         selected.value = !selected.value
                       },
                       modifier = Modifier.size(24.dp)
                   ) {
                            AppIcon(
                                icon = R.drawable.love,
                                tint = if(selected.value) Red else Color.Unspecified
                            )
                   }



                }
            }
        }
    }
}

@Composable
fun CustomChipScreen(
    menu: Menu,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onValueChange:(Int) -> Unit
){
    TextButton(onClick = {
        onValueChange(menu.id)
    },
        shape = RoundedCornerShape(22.dp),
        colors = ButtonDefaults.textButtonColors(
            containerColor = if(selected) DarkGreen else Gray_1,
            contentColor = if(selected) Color.White else TextColor
        ),
        contentPadding = PaddingValues(15.dp),
        modifier = modifier.padding(end = 10.dp)
    ) {

        Text(
            text = menu.title,
            style = TextStyle(
                fontSize = 20.sp,
                fontWeight = FontWeight.W400
            )
        )
    }
}

@Composable
fun SearchBar(
    text: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
){
    TextField(
        value = text,
        onValueChange = onValueChange,
        placeholder = {
            Text(
                text = stringResource(R.string.search),
                style = TextStyle(
                    color = DarkGray_1,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.W400
                )
            )
        },
        leadingIcon = {
            AppIcon(icon = R.drawable.search)
        },
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.5.dp),
        singleLine = true,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
        colors = TextFieldDefaults.colors(
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            cursorColor = DarkGreen
        )
    )
}

@Composable
fun TextDescription(){
    Text(
        text = stringResource(R.string.our_way_of_loving_you_back),
        style = TextStyle(
            fontSize = 25.sp,
            fontWeight = FontWeight.W700,
            color = Color.Black
        ),
         modifier = Modifier.padding(top = 20.dp)
    )
}
@Composable
private fun Header(){
    Row(
        modifier = Modifier.fillMaxWidth().padding(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        IconButtonComponent(icon = R.drawable.menu, onClick = {})
        AppLogo(size = 58.dp)
        IconButtonComponent(icon = R.drawable.bag, onClick = {})
    }
}