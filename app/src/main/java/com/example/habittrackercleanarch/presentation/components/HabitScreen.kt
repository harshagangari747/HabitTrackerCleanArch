package com.example.habittrackercleanarch.presentation.components

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import com.example.habittrackercleanarch.R
import com.example.habittrackercleanarch.data.local.model.HabitDTO
import com.example.habittrackercleanarch.presentation.viewmodel.HabitTrackViewModel
import com.example.habittrackercleanarch.ui.theme.HabitTrackerCleanArchTheme
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.habittrackercleanarch.domain.model.AppState
import com.example.habittrackercleanarch.domain.model.Habit
import com.example.habittrackercleanarch.util.toDTO
import java.text.SimpleDateFormat


@Composable
fun HabitScreen() {
    val viewModel: HabitTrackViewModel = hiltViewModel()

    val habitSate = viewModel.habitsList.collectAsStateWithLifecycle()

    val state = habitSate.value

    when (state) {
        is AppState.Success<*> -> {
            ConstraintLayout(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight()
            ) {
                Habits(
                    (state.data as List<Habit>).toDTO(),
                    onAddHabitAchieved = { id ->
                        Log.d("ID", "HabitScreen: clicked $id")
                        viewModel.habitAchieved(id)

                    },
                    viewModel
                )

            }

        }

        AppState.Loading -> {
            Log.d("Loading", "HabitScreen: Loading")
        }
    }


}

@Composable
fun Habits(
    habits: List<HabitDTO>,
    onAddHabitAchieved: (Int) -> Unit,
    viewModel: HabitTrackViewModel
) {

    val showDialog = remember { mutableStateOf(false) }

    LazyColumn() {
        items(habits) { it ->
            ConstraintLayout(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 20.dp)
            ) {
                val (title, doneBtn, streak, streakIcon, streakDate) = createRefs()


                Text(
                    text = "${it.name}",
                    modifier = Modifier.constrainAs(title) {
                        start.linkTo(parent.start)
                        top.linkTo(parent.top)
                        bottom.linkTo(parent.bottom)
                    }
                )
                Button(
                    onClick = {
                        onAddHabitAchieved(it.id)

                    }, modifier = Modifier
                        .padding(0.dp)
                        .constrainAs(doneBtn) {
                            end.linkTo(parent.end)
                            top.linkTo(parent.top)
                            bottom.linkTo(parent.bottom)
                        }) {
                    Icon(
                        painter = painterResource(R.drawable.check),
                        contentDescription = "check",
                        modifier = Modifier
                            .width(20.dp)
                            .height(20.dp)
                    )
                }

                LazyRow(modifier = Modifier.constrainAs(streak) {
                    top.linkTo(title.bottom)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }) {

                    items(it.datesAchieved) { date ->
                        Icon(
                            painter = painterResource(R.drawable.check),
                            contentDescription = "streak",
                            modifier = Modifier
                                .constrainAs(streakIcon) {
                                    start.linkTo(streak.start)
                                    top.linkTo(streak.top)
                                }
                                .size(25.dp)
                        )
                        Text(text = "${SimpleDateFormat("MM/dd").format(date)}", modifier = Modifier.constrainAs(streakDate) {
                            start.linkTo(streakIcon.start)

                            top.linkTo(streakIcon.bottom)
                        })
                    }
                }
            }
        }
    }

    FloatingActionButton(
        onClick = {
            showDialog.value = true
        }, Modifier
            .padding(top = 700.dp, start = 280.dp)
            .size(75.dp)
    ) {
        Icon(
            painter = painterResource(R.drawable.outline_add_24),
            contentDescription = "addhabit",
            modifier = Modifier.size(40.dp)
        )

    }

    if (showDialog.value) {
        inputForm(showDialog) { name ->
            viewModel.addNewHabit(name)
        }
    }
}

@Composable
fun inputForm(showDialog: MutableState<Boolean>, callback: (String) -> Unit) {
    val habitName = mutableStateOf("")
    AlertDialog(
        title = {
            Text(text = "Add a new habit")
        },
        text = {
            TextField(
                label = {
                    Text("Give a name to the habit")
                },
                value = habitName.value,
                onValueChange = { habitName.value = it },
            )

        },
        onDismissRequest = {},
        confirmButton = {
            Button({
                callback(habitName.value)
                showDialog.value = false
            }) {
                Text(text = "OK")
            }

        },
        dismissButton = {
            Button({
                showDialog.value = false
            }) {
                Text("Cancel")
            }
        }
    )

}

@Composable
@Preview(showBackground = true)
fun preview() {
    HabitTrackerCleanArchTheme() {
        HabitScreen()
    }
}
