package com.example.contacts

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contacts.ui.theme.ContactsTheme

@Composable
fun ContactDetails(contact: Contact) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ContactPhotoOrInitials(contact)

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = buildNameAndSurname(contact),
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = contact.familyName,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
            if (contact.isFavorite) {
                Spacer(modifier = Modifier.width(8.dp))
                Icon(
                    painter = painterResource(android.R.drawable.star_big_on),
                    contentDescription = "Избранное",
                    tint = Color.Unspecified,
                    modifier = Modifier.size(28.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(50.dp))

        InfoRow(labelRes = R.string.phone, value = contact.phone)
        Spacer(modifier = Modifier.height(16.dp))
        InfoRow(labelRes = R.string.address, value = contact.address)
        contact.email?.let {
            Spacer(modifier = Modifier.height(16.dp))
            InfoRow(labelRes = R.string.email, value = it)
        }
    }
}

@Composable
private fun ContactPhotoOrInitials(contact: Contact, modifier: Modifier = Modifier) {
    val photoHeight = 80.dp
    val photoWidth = 120.dp
    val photoSize = 80.dp
    if (contact.imageRes != null) {
        Image(
            painter = painterResource(contact.imageRes),
            contentDescription = "Фото контакта",
            modifier = modifier
                .size(width = photoWidth, height = photoHeight),
            contentScale = ContentScale.Crop
        )
    } else {
        Box(
            modifier = modifier.size(photoSize),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.circle),
                contentDescription = null,
                modifier = Modifier.matchParentSize(),
                colorFilter = ColorFilter.tint(Color.LightGray)
            )
            Text(
                text = getInitials(contact),
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
    }
}

@Composable
private fun InfoRow(labelRes: Int, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.CenterEnd
        ) {
            Text(
                text = "${stringResource(labelRes)}:",
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f),
                modifier = Modifier.padding(end = 8.dp)
            )
        }
        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = value,
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}

private fun buildNameAndSurname(contact: Contact): String {
    return if (contact.surname != null) {
        "${contact.name} ${contact.surname}"
    } else {
        contact.name
    }
}

private fun getInitials(contact: Contact): String {
    val first = contact.name.take(1)
    val last = contact.familyName.take(1)
    return "$first$last"
}

@Preview(showBackground = true, name = "Без аватар, избранный, с email", showSystemUi = true)
@Composable
private fun PreviewContactWithoutPhotoAndFavorite() {
    ContactsTheme {
        Surface {
            ContactDetails(
                contact = Contact(
                    name = "Евгений",
                    surname = "Андреевич",
                    familyName = "Лукашин",
                    imageRes = null,
                    isFavorite = true,
                    phone = "+7 495 495 95 95",
                    address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
                    email = "ELukashin@practicum.ru"
                )
            )
        }
    }
}

@Preview(showBackground = true, name = "С аватар, не избранный, без email", showSystemUi = true)
@Composable
private fun PreviewContactWithPhotoWithoutFavorite() {
    val sampleImageRes = R.drawable.avatar
    ContactsTheme {
        Surface {
            ContactDetails(
                contact = Contact(
                    name = "Василий",
                    surname = null,
                    familyName = "Кузякин",
                    imageRes = sampleImageRes,
                    isFavorite = false,
                    phone = "---",
                    address = "Ивановская область, дер. Крутово, д. 4",
                    email = null
                )
            )
        }
    }
}