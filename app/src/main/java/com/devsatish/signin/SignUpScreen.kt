package com.devsatish.signin

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.devsatish.signin.ui.theme.DarkBlue
import com.devsatish.signin.ui.theme.LightBlue

@Composable
fun SignUpScreen(navController: NavController) {

    val scrollState = rememberScrollState()

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmpsword by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = DarkBlue)
    ) {

        Column {

            //Top back icon $ title bar
            Row(
                modifier = Modifier.fillMaxWidth()
                    .padding(start = 16.dp, top = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier.size(50.dp)
                        .background(color = LightBlue, shape = CircleShape)
                        .clickable(onClick = {

                        }),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back to login",
                        tint = Color.White,
                        modifier = Modifier.size(30.dp)
                    )
                }

                Spacer(Modifier.width(12.dp))

                Text(
                    text = "Create Account",
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold

                )
            }

            Spacer(Modifier.height(30.dp))

            Column(
                modifier = Modifier.fillMaxSize()
                    .verticalScroll(scrollState)
                    .background(color = Color.White,
                        shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp))
            ) {

                Spacer(Modifier.height(10.dp))

               Column(
                   modifier = Modifier.padding(20.dp),
                   verticalArrangement = Arrangement.spacedBy(12.dp)
               ) {

                   Column {
                       Text(
                           text = "Name",
                           color = Color.DarkGray
                       )

                       TextField(
                           value = name,
                           onValueChange = { name = it },
                           modifier = Modifier.fillMaxWidth(),
                           singleLine = true,
                           colors = TextFieldDefaults.colors(
                               unfocusedContainerColor = Color.Transparent,
                               focusedContainerColor = Color.Transparent,
                               focusedIndicatorColor = LightBlue,
                               unfocusedIndicatorColor = LightBlue,
                               cursorColor = LightBlue
                           ),
                           textStyle = LocalTextStyle.current.copy(
                               fontSize = 16.sp,
                               fontWeight = FontWeight.Bold
                           )
                       )

                   }

                 Column {
                     Text(
                         text = "Email",
                         color = Color.DarkGray
                     )

                     TextField(
                         value = email,
                         onValueChange = { email = it },
                         modifier = Modifier.fillMaxWidth(),
                         colors = TextFieldDefaults.colors(
                             unfocusedContainerColor = Color.Transparent,
                             focusedContainerColor = Color.Transparent,
                             focusedIndicatorColor = LightBlue,
                             unfocusedIndicatorColor = LightBlue,
                             cursorColor = LightBlue
                         ),
                         textStyle = LocalTextStyle.current.copy(
                             fontSize = 16.sp,
                             fontWeight = FontWeight.Bold
                         ),
                         singleLine = true
                     )
                 }

                 Column {
                     Text(
                         text = "Phone",
                         color = Color.DarkGray
                     )

                     TextField(
                         value = phone,
                         onValueChange = { phone = it },
                         modifier = Modifier.fillMaxWidth(),
                         colors = TextFieldDefaults.colors(
                             unfocusedContainerColor = Color.Transparent,
                             focusedContainerColor = Color.Transparent,
                             focusedIndicatorColor = LightBlue,
                             unfocusedIndicatorColor = LightBlue,
                             cursorColor = LightBlue
                         ),
                         textStyle = LocalTextStyle.current.copy(
                             fontSize = 16.sp,
                             fontWeight = FontWeight.Bold
                         ),
                         singleLine = true
                     )

                 }

                   Column {
                       Text(
                           text = "Date of Birth",
                           color = Color.DarkGray
                       )

                       TextField(
                           value = dob,
                           onValueChange = { dob = it },
                           modifier = Modifier.fillMaxWidth(),
                           colors = TextFieldDefaults.colors(
                               unfocusedContainerColor = Color.Transparent,
                               focusedContainerColor = Color.Transparent,
                               focusedIndicatorColor = LightBlue,
                               unfocusedIndicatorColor = LightBlue,
                               cursorColor = LightBlue
                           ),
                           textStyle = LocalTextStyle.current.copy(
                               fontSize = 16.sp,
                               fontWeight = FontWeight.Bold
                           ),
                           singleLine = true
                       )
                   }

                  Column {
                      Text(
                          text = "Password",
                          color = Color.DarkGray
                      )

                      TextField(
                          value = password,
                          onValueChange = { password = it },
                          modifier = Modifier.fillMaxWidth(),
                          colors = TextFieldDefaults.colors(
                              unfocusedContainerColor = Color.Transparent,
                              focusedContainerColor = Color.Transparent,
                              focusedIndicatorColor = LightBlue,
                              unfocusedIndicatorColor = LightBlue,
                              cursorColor = LightBlue
                          ),
                          textStyle = LocalTextStyle.current.copy(
                              fontSize = 16.sp,
                              fontWeight = FontWeight.Bold
                          ),
                          singleLine = true
                      )
                  }

                Column {
                    Text(
                        text = "Confirm Password",
                        color = Color.DarkGray
                    )

                    TextField(
                        value = confirmpsword,
                        onValueChange = { confirmpsword = it },
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.colors(
                            unfocusedContainerColor = Color.Transparent,
                            focusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = LightBlue,
                            unfocusedIndicatorColor = LightBlue,
                            cursorColor = LightBlue
                        ),
                        textStyle = LocalTextStyle.current.copy(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        ),
                        singleLine = true
                    )
                }

                   Spacer(Modifier.height(20.dp))

                   Button(
                       onClick = { },
                       colors = ButtonDefaults.buttonColors(
                           containerColor = LightBlue,
                           contentColor = Color.White
                       ),
                       modifier = Modifier
                           .fillMaxWidth()
                           .height(50.dp),
                       shape = RoundedCornerShape(15.dp)
                   ) {
                       Text(
                           text = "CREATE ACCOUNT",
                           fontSize = 16.sp,
                           fontWeight = FontWeight.Bold
                       )
                   }

                   Spacer(Modifier.height(10.dp))

                   Row(
                       modifier = Modifier.fillMaxWidth(),
                       horizontalArrangement = Arrangement.Center,
                       verticalAlignment = Alignment.CenterVertically
                   ) {
                       Text(
                           "Already have an account?",
                           color = Color.Gray
                       )
                       Text(
                           " LOG IN ",
                           color = LightBlue,
                           fontWeight = FontWeight.Bold,
                           modifier = Modifier.clickable(onClick = {
                               navController.navigate("LogIn")
                           })
                       )
                   }


               }

            }

        }

    }
}