package com.example.tipcalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.ceil
import com.example.tipcalculator.ui.theme.TipCalculatorTheme
import java.text.NumberFormat
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TipCalculatorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    setContent{
                        TipCalculatorPreview()
                    }



                }
            }
        }
    }

}

data class BillAmount(val tipAmount:String,val billAmount:String,val roundedBillAmount:String)


@Composable
fun DisplayTipAmount(value:String="00.00"){
    Column (
        modifier=Modifier
            .fillMaxHeight(0.1f)
            .fillMaxWidth()

        ,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){

        Text(
            modifier=Modifier
                .fillMaxWidth()
                .align(Alignment.CenterHorizontally)
                .padding(10.dp)

            ,

            text= stringResource(R.string.tip_amount,value),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color=Color.White

        )
    }
}

@Composable
fun DisplayActualBillAmount(value:String="00.00") {

    Row (
        modifier=Modifier
            .fillMaxWidth()
        ,
        horizontalArrangement = Arrangement.SpaceBetween,

        ){

        Text(
            modifier=Modifier
                .weight(0.5f)

                .padding(8.dp),
            text = stringResource(R.string.actual_bill),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.LightGray

        )
        Text(
            modifier=Modifier
                .weight(0.5f)

                .padding(8.dp)
            ,
            textAlign = TextAlign.Right,
            text = value,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.LightGray

        )
    }



}

private fun calculateTipAmount(value:Double,tipPercentage:Double=15.0):BillAmount{
    val tip=tipPercentage/100*value;
    val total=tip+value
    val roundedBillAmount=ceil(total)
    return BillAmount(NumberFormat.getInstance().format(tip),NumberFormat.getInstance().format(total),NumberFormat.getInstance().format(roundedBillAmount))
}

@Composable
fun TipCalculator(modifier:Modifier=Modifier,value:String,onValueChange:(String)->Unit){
    Column(
        modifier=Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .fillMaxHeight(0.111f)
            .border(width = 0.4.dp, color = Color.DarkGray)
        ,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ){
        TextField(
            value=value,
            onValueChange = onValueChange,
            modifier=Modifier
                .fillMaxWidth()
                .background(Color(0xFF0A192F)),
            label = { Text(text = stringResource(R.string.bill_amount)) },
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType=KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            textStyle = TextStyle(
                color = Color.LightGray,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            ),
            colors=TextFieldDefaults.colors(
                focusedTextColor = Color.LightGray,
                unfocusedTextColor = Color.LightGray,
                focusedLabelColor = Color.LightGray,
                unfocusedLabelColor = Color.LightGray,
                cursorColor = Color.LightGray,
                focusedIndicatorColor = Color(0xFF010814),
                unfocusedIndicatorColor = Color(0xFF010814),
                // optional: background fill
                focusedContainerColor = Color(0xFF010814),
                unfocusedContainerColor = Color(0xFF010814)

            )
        )
    }
}


@Composable
fun DisplayTipHeader(modifier:Modifier=Modifier){
    Column(
        modifier=Modifier
            .fillMaxWidth()
            .fillMaxHeight(0.1f)
            .padding(
                10.dp
            )
            .border(width = 0.1.dp, color = Color.DarkGray)
            .background(Color(0xFF010814)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,

        ) {


        Text(

            text = "TIP",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            color=Color.White
        )
    }
}


@Composable
fun TotalAmountToBePaid(modifier:Modifier=Modifier,value:String="00.00"){
    Row (
        modifier=Modifier
            .fillMaxWidth()
        ,
        horizontalArrangement = Arrangement.SpaceBetween,

        ){

        Text(
            modifier=Modifier
                .weight(0.70f)

                .padding(8.dp),
            text = stringResource(R.string.bill_amount),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.LightGray

        )
        Text(
            modifier=Modifier
                .weight(0.30f)

                .padding(8.dp)
            ,
            textAlign = TextAlign.Right,
            text = value,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.LightGray

        )
    }
}




@Composable
fun CalculatedTipAmount(modifier:Modifier=Modifier,value:String){
    Row (
        modifier=Modifier
            .fillMaxWidth()
        ,
        horizontalArrangement = Arrangement.SpaceBetween,

        ){

        Text(
            modifier=Modifier
                .weight(0.75f)

                .padding(8.dp),
            text = stringResource(R.string.tip_amount),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.LightGray

        )
        Text(
            modifier=Modifier
                .weight(0.25f)

                .padding(8.dp)
            ,
            textAlign = TextAlign.Right,
            text = value,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.LightGray

        )
    }


}

@Composable
fun RoundedBillAmount(modifier:Modifier=Modifier,roundedBillAmount:String="00") {
    Row (
        modifier=Modifier
            .fillMaxWidth()
        ,
        horizontalArrangement = Arrangement.SpaceBetween,

        ){

        Text(
            modifier=Modifier
                .weight(0.75f)

                .padding(8.dp),
            text = stringResource(R.string.total_rounded_bill),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.LightGray

        )
        Text(
            modifier=Modifier
                .weight(0.25f)

                .padding(8.dp)
            ,
            textAlign = TextAlign.Right,
            text = roundedBillAmount,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.LightGray

        )
    }

}

@Composable
fun RoundTheBill(modifier:Modifier=Modifier,roundedAmountStatus:Boolean=false,onRoundUpChanged:(Boolean)->Unit){
    Row (
        modifier=Modifier
            .fillMaxWidth()
        ,
        horizontalArrangement = Arrangement.SpaceBetween,

        ) {
        Text(
            modifier=Modifier
                .weight(0.75f)

                .padding(8.dp),
            text = stringResource(R.string.rounded_bill),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.LightGray

        )
        Switch(
            checked = roundedAmountStatus,
            onCheckedChange = onRoundUpChanged,
        )
    }
}


@Composable
    fun CustomTipComponent(modifier:Modifier=Modifier,value:String="00.00",onValueChange: (String) -> Unit){
        Column(
            modifier=Modifier
                .fillMaxWidth()
                .padding(10.dp)
                .fillMaxHeight(0.1f)
                .border(width = 0.4.dp, color = Color.DarkGray)
            ,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center

        ){
            TextField(
                value=value,
                onValueChange = onValueChange,
                modifier=Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF010814)),
                label = { Text(text = stringResource(R.string.enter_tip_range)) },
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType=KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
                textStyle = TextStyle(
                    color = Color.LightGray,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                ),
                colors=TextFieldDefaults.colors(
                    focusedTextColor = Color.LightGray,
                    unfocusedTextColor = Color.LightGray,
                    focusedLabelColor = Color.LightGray,
                    unfocusedLabelColor = Color.LightGray,
                    cursorColor = Color.LightGray,
                    focusedIndicatorColor = Color(0xFF010814),
                    unfocusedIndicatorColor = Color(0xFF010814),
                    // optional: background fill
                    focusedContainerColor = Color(0xFF010814),
                    unfocusedContainerColor = Color(0xFF010814)

                )
            )
        }


    }

@Composable
fun DisplayCalculatedActualAmount(modifier:Modifier=Modifier,
                                  amountInput:String,tip:String,
                                  totalBillAmount:String,
                                  roundedBillAmount: String="00",
                                  roundedAmountStatus:Boolean=false,
                                  onRoundUpChanged:(Boolean)->Unit
){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
            .fillMaxHeight()

        ,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier=Modifier.padding(10.dp))
        DisplayActualBillAmount(value=amountInput)
        Spacer(modifier=Modifier.padding(10.dp))
        CalculatedTipAmount(value=tip)
        Spacer(modifier=Modifier.padding(10.dp))
        TotalAmountToBePaid(value=totalBillAmount)
        Spacer(modifier=Modifier.padding(10.dp))
        RoundTheBill(
            roundedAmountStatus = roundedAmountStatus,
            onRoundUpChanged = { onRoundUpChanged(it) }
        )
        Spacer(modifier=Modifier.padding(10.dp))
        if(roundedAmountStatus)
            RoundedBillAmount(roundedBillAmount=roundedBillAmount)

    }
}

@Composable
fun TipCalculatedDisplay(modifier:Modifier=Modifier,
                         amountInput:String,
                         onValueChange:(String)->Unit,
                         tip:String,totalBillAmount:String,
                         tipRange:String,
                         onTipRangeChange:(String)->Unit,
                         roundedAmountStatus:Boolean=false,
                         onRoundUpChanged:(Boolean)->Unit,
                         roundedBillAmount:String=""
                         ){
    Column(
         modifier=Modifier
             .padding(10.dp)
             .fillMaxSize()
             .border(width = 0.1.dp, color = Color.DarkGray, RoundedCornerShape(10.dp))
        ,

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ){
        Spacer(modifier=Modifier.height(18.dp))
        CustomTipComponent(value=tipRange,onValueChange = {onTipRangeChange(it)})
        Spacer(modifier=Modifier.height(10.dp))
        TipCalculator(value=amountInput,onValueChange = {onValueChange(it)})
        Spacer(modifier=Modifier
            .padding(10.dp)
            .height(1.dp)
            .fillMaxWidth()
            .border(width = 1.dp, color = Color.DarkGray))
        DisplayCalculatedActualAmount(
            amountInput=amountInput,
            tip=tip,
            totalBillAmount=totalBillAmount,
            roundedAmountStatus = roundedAmountStatus,
            onRoundUpChanged = {onRoundUpChanged(it)},
            roundedBillAmount=roundedBillAmount
            )

    }
}


    @Composable
    fun TipCalculatorLayout(modifier:Modifier=Modifier.fillMaxSize()){

        var amountInput by remember { mutableStateOf("") }
        val amount=amountInput.toDoubleOrNull()?:0.0
        var tipRange by remember { mutableStateOf("") }
        val billAmountInstance:BillAmount=calculateTipAmount(amount,tipRange.toDoubleOrNull()?:0.0)
        val tip=billAmountInstance.tipAmount;
        val totalBillAmount=billAmountInstance.billAmount
        var roundedAmountStatus by remember { mutableStateOf(false) }
        val roundedBillAmount= billAmountInstance.roundedBillAmount


        Column(
            modifier=modifier
                .fillMaxSize()
                .background(color = Color(0xFF010814))
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,


            ) {

            DisplayTipHeader()
            TipCalculatedDisplay(
                amountInput=amountInput,
                onValueChange = {amountInput=it},
                tip=tip,
                totalBillAmount=totalBillAmount,
                tipRange=tipRange,
                onTipRangeChange = {tipRange=it},
                roundedAmountStatus = roundedAmountStatus,
                onRoundUpChanged = {roundedAmountStatus=it},
                roundedBillAmount=roundedBillAmount

            )

//            DisplayTheTipRange()
//            CustomTipComponent(value=tipRange,onValueChange = {tipRange=it})
//            TipComponentTwo(tip=tip,value=amountInput,onValueChange = {amountInput=it},totalBillAmount=totalBillAmount)


        }
    }

    @Composable
    @Preview
    fun TipCalculatorPreview(modifier:Modifier=Modifier){
        TipCalculatorLayout()
    }