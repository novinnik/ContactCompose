package com.practicum.contactcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.contactcompose.ui.theme.ContactComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContactComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ContactDetails(
                        getContactsWithPhoto(),
                        modifier = Modifier.padding(innerPadding)
                    )
                }

            }
        }
    }
}


@Preview(name="contactProfileWithPhoto", showSystemUi = true, showBackground = true)
@Composable
private fun ViewContactWithPhotoAndFavorites(){
    ContactComposeTheme {
        ContactDetails(getContactsWithPhoto(), Modifier)
    }
}

@Preview(name="contactProfileNoPhoto", showSystemUi = true)
@Composable
private fun ViewContactNoPhotoAndFavorites(){
    ContactComposeTheme {
        ContactDetails(getContactsNoPhoto(), Modifier)
    }
}

@Composable
fun ContactDetails(contact: Contact, modifier: Modifier){
    Column (
        modifier = modifier.fillMaxWidth()
    ){
        ViewPhotoProfile(contact)
        ViewFullNameProfile(contact)
        ViewInfoProfile(contact)
    }
}

@Composable
fun ViewPhotoProfile(contact: Contact){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        contentAlignment = Alignment.Center
    ){
        if (contact.imageRes != null){
            ShowImage(contact.imageRes)
        } else {
            val initials = remember {
                "${contact.name.take(1).uppercase()}${contact.familyName.take(1).uppercase()}"
            }
            ShowInitials(initials)
        }
    }
}

@Composable
fun ShowImage(urlImage: Int){
    Image(
        modifier = Modifier.size(240.dp, 120.dp),
        painter = painterResource(urlImage),
        contentDescription = null
    )
}

@Composable
fun ShowInitials(initials: String) {
    Box(contentAlignment = Alignment.Center) {
        Icon(
            modifier = Modifier.size(96.dp),
            painter = painterResource(R.drawable.circle),
            contentDescription = null,
            tint = Color.LightGray
        )
        Text(text = initials, fontSize = 32.sp)
    }
}

@Composable
fun ViewFullNameProfile(contact: Contact){
    val name = contact.name
    val surname = contact.surname?: ""
    val family = contact.familyName
    val isFavorite = contact.isFavorite

    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        //Имя и отчество
        Text(
            text = "$name $surname",
            style = MaterialTheme.typography.titleMedium,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Start,
        )
        //Фамилия
        Row(verticalAlignment = Alignment.CenterVertically){
            Text(
                text = family,
                style = MaterialTheme.typography.titleMedium,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            //Избранное
            if (isFavorite){
                Image(
                    modifier = Modifier.padding(start = 8.dp),
                    painter = painterResource(android.R.drawable.star_big_on),
                    contentDescription = null
                )
            }
        }
    }
}

@Composable
fun ViewInfoProfile(contact: Contact){
    val phone = contact.phone
    val address = contact.address
    val email = contact.email

    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 12.dp)
        .padding(top = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
        ){
       // val resources = LocalResources.current
        InfoRow(
            stringResource(R.string.phone),
            phone
        )
        InfoRow(
            stringResource(R.string.address),
            address
        )
        email?.let {
            InfoRow(
                stringResource(R.string.email),
                it
            )
        }
    }
}

@Composable
fun InfoRow(resource:String, value: String){
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ){
            Text(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 8.dp),
                text = "$resource:",
                style = TextStyle(fontStyle = FontStyle.Italic, fontSize = 16.sp),
                textAlign = TextAlign.End
            )
            Text(
                modifier = Modifier.weight(1f),
                text = value,
                style = TextStyle(fontSize = 16.sp)
            )
        }
}

private fun getContactsWithPhoto(): Contact{
    return Contact(
        "Василий",
        "",
        "Кузякин",
        R.drawable.foto,
        false,
        "---",
        "Ивановская область, дер. Крутово, д.4",
        null
    )
}

private fun getContactsNoPhoto(): Contact{
    return Contact(
        "Евгений",
        "Андреевич",
        "Лукашин",
        null,
        true,
        "+7 495 495 95 95",
        "г. Москва, 3-я улица Строителей, д.25, кв. 12",
        "Elukashin@practicum.ru"
    )
}