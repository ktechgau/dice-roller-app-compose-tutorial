package com.example.dicerollerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.dicerollerapp.ui.theme.DiceRollerAppTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DiceRollerAppTheme {
                DiceRollerApp()
                }
            }
        }
    }

@Composable
/*
Explanation of Modifier:
This function allows a modifier to be passed in. The default value of the modifier parameter is Modifier object
The default value of a parameter lets anyone who calls this method in the future decide whether to pass the value for the parameter.
If they pass their own Modifier object they can customise the behaviour and decorations of the UI.
If they choose not to pass a Modifier object, it assumes the default value (which is the plain Modifier object)
 */

fun DiceWithButtonImage(modifier: Modifier = Modifier){
    /*
    Composables are stateless by default (they don't hold value and can be recomposed which results in the value being reset.
    If you didn't want the reset or you wanted to hold a value, you can use the 'remember' composable.
    ** The following imports are also necessary extensions functions of State

    import androidx.compose.runtime.getValue
    import androidx.compose.runtime.setValue
    import androidx.compose.runtime.mutableStateOf
     */

    var result by remember {mutableStateOf(1)}

    val imageResource = when (result){
        1 -> R.drawable.dice_1
        2 -> R.drawable.dice_2
        3 -> R.drawable.dice_3
        4 -> R.drawable.dice_4
        5 -> R.drawable.dice_5
        else -> R.drawable.dice_6
    }

    Column( modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
        ){
        Image(
            painterResource(imageResource),
            contentDescription = result.toString()

        )

        Spacer(modifier = Modifier.height(16.dp))

        /*
        A lambda is a function literal (instead of declared with a "fun" it is written inline and passed as an expression)

         */
        Button(onClick = { result = (1..6).random()}){
            Text(stringResource(R.string.roll))
        }
    }
}

/*
fillMaxSize() layout fills the entire screen
wrapContentSize(Alignment.Center) specifies that available space should at least be as large as the components inside.
*/

@Preview
@Composable
fun DiceRollerApp(){
    DiceWithButtonImage(modifier = Modifier
        .fillMaxSize()
        .wrapContentSize(Alignment.Center)
    )
}