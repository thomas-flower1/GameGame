## Student Information
- **Student Name:** Thomas Flowers
- **Student ID:** 123425562
- **Module:** Mobile Applications Design (CS4415 / CS6314)
- **Programme:** CS401
- **Submission Date:** 21/12/26
- **GitHub Link: ** [Github](https://github.com/thomas-flower1/GameGame)

## App Overview / App Purpose
A simple turn-based game that tests the user's knowledge of Kotlin, made in Kotlin. The user must try and answer as many questions as they can correctly until they run out of health. At the same time the user must choose attacks to reduce the enemies health. Questions include finding errors in a variety of code segments. The intention of the game is to make something engaging that helps users get familiar with Compose and Kotlin.

The app consists of five main screens: **Title Screen**, **Tutorial Screen**, **Action Screen**, **Quiz Screen** and **Game Over Screen**. The UIs of which can be seen below.

| ![Title](title.png) | ![Tutorial](tutorial.png) | ![Action](action.png) |
| :-----------------: | :-----------------------: | :-------------------: |

| ![Question](question.png) | ![Game Over](game_over.png) |
| :-----------------------: | :-------------------------: |
## Intended Users
The intended users of this app are anyone who wants to gamify learning Kotlin and Jetpack Compose. This could be students learning it for college, software engineers coming from other languages or anyone curious about mobile app development. The app is aimed at people who don't want to just read about syntax but would rather read and interact with real code.

This means that there is a large demographic who could find value in the app and the game aspect is intended to make users want to come back and beat their high score.

## Main Features Implemented
_Describe some of the main features of the application._
### Feature 1. Actions
The player can choose between three different actions: **Attack**, **Item** and **Run**.

**Attack** deals a fixed amount of damage to the duck and progresses the game state. **Item**, on the other hand, heals the player by a certain amount, without exceeding the maximum health of 100. The number of times the player can heal is determined by the quantities displayed next to each healing item.

Finally, **Run** provides a way to quit the game. Selecting this option brings up a confirmation window before the player exits.

| ![Attack](attack.png) | ![Item](item.png) | ![Run](run.png) |
|:-:|:-:|:-:|

### Feature 2. The Quiz Class
This class is responsible for parsing, loading and displaying the quiz questions on the screen. Upon initialisation, a single Quiz object is created, which loads the entire file into memory. Each time the player enters the Task game state, a random question is selected, and its corresponding solution line is also retrieved.

The Quiz object contains a method responsible for displaying the selected question on the screen and handling player input through the D-pad buttons, allowing the player to select an answer.

Depending on whether the selected answer is correct or incorrect, the next piece of dialogue is determined accordingly.

### Feature 3. Dialogue
Dialogue is another important part of the application. Enemy dialogue is randomly selected from a text file. I randomly select a line from this file and render it on the screen inside the dialogue textbox.

To mimic other games in this genre, each letter is appended at a fixed time interval. This is implemented in Compose using a coroutine which appends the next character after each delay. Each time the string is updated, Compose detects the state change and recomposes the relevant parts of the UI to display the updated text.

While the enemy dialogue is read from a file, the other dialogue sections use hardcoded values, as their contents remain the same throughout the application. An example of this is the dialogue displayed when the player answers a question correctly or incorrectly. These dialogue options are hardcoded into the functions that handle them.

Both approaches use the same helper function to implement the typewriter effect and display the characters on screen, avoiding duplicated code. A visual representation of this is available in the video demo.

### Feature 4. The Game Over Screen
The Game Over screen is relatively straightforward, as it retrieves several variables from the `Entity` object. This object tracks the number of successful attacks and enemies defeated, which are used to calculate the player's score. The scoring system awards 10 points for each enemy defeated and 1 point for each successful attack.

Once the player loses all their health, the game transitions from the main game loop into the Game Over state, where the player's final score is displayed. The previous high score is also retrieved from persistent memory and displayed. If the player achieves a higher score during the current run, the stored high score is updated accordingly.

The completed Game Over screen, including the scoring information, can be seen below:

TODO ADD A SCREENSHOT OF THE COMPLETED GAME OVER SCREEN

## App Structure
_Describe the main screens/activities/fragments and how the user navigates between them._

The app structure is based on a state machine, which I think is best described with a diagram:

![State Machine|700](state_machine.png)

The app is composed of a single activity with many states. The user changes state by selecting one of the on-screen options with the arrow buttons and confirming with "A". This rerenders the screen and progresses the game state.

The user can go back one state if they are in either the **Attack**, **Item** or **Run** Screen.

In summary, the user navigates the screens by using the arrow buttons to select an option and the A button to confirm it and move to the next screen.

The code is split across many files as seen below:

com.example.project/
├── data/
├── helper/
│   └── Helper.kt
├── logic/
│   └── Interact.kt
├── models/
│   ├── Enums.kt
│   └── Models.kt
├── ui/
│   ├── theme/
│   ├── Components.kt
│   └── Screens.kt
└── MainActivity.kt

- **Helper.kt** – Contains helper functions, primarily responsible for reading and processing CSV data.
- **Interact.kt** – Contains the button interaction logic. This includes moving the cursor up and down and selecting options using the "A" button.
- **Enums.kt** – Contains all enumerations used by the `Entity` and `GameManager` classes. These enums track player stats and the current game state.
- **Models.kt** – Contains the Kotlin class definitions used throughout the project. The most notable classes are `GameManager`, `Quiz` and `Entity`. This file defines the class structures and their associated methods.
- **Components.kt** – Contains reusable Jetpack Compose components used by elements within the main screens.
- **Screens.kt** – Contains the main functions called by `MainActivity`, depending on the current game state. It includes the composables responsible for rendering each of the main screens.

## Data Model
The `GameManager` stores all the important information for each round of the game. As a result, all the main functions take a reference to this object as a parameter and operate on the data stored within it. The `GameManager` is initialised at the start of the application and stores information such as the window dimensions, current game state and much more. Essentially, the `GameManager` is used to share important variables between the different screens of the application..

In addition to the `GameManager`, it was important to have some structure in how the questions and tutorial text were stored.  A different approach was used for each. Because of the way in which the tutorial text is setup, I found it easier to use a csv to store the text for each screen. This solution wasn't the most pretty and would have benefit from the approach I settled on later for the `Quiz`

The quiz questions are stored in a single text file where each question separated by a `---` delimiter. Each section contains the question itself and a corresponding solution line which identifies the correct answer.

When the file is loaded by the `Quiz` class, it is split using the `---` delimiter. In simple terms, we read the file and store it as an array of question strings. The `Quiz` class then has a method that compares the index to the solution index, which determines whether the answer is correct or not.

```csv
@Composable  
fun example() {  
  Text(  
    modifier.padding(10.dp),  
    text = "Hello World",  
    fontSize = 10.sp  
    )  
}  
4  
---
```

Due to the nature of my app, there is not much need for persistent data. However, I used Room for one section of the application: tracking the high score. This is fetched whenever the player runs out of health and is updated if the current score is higher than the existing high score.

## Technical implementation

## UI and Design Decisions
The layout of the UI is based on many different emulators available on the app store. These all mimic the design of the original Game Boy since those are the games they often emulate. Mine omits some of the extra buttons but the main 4 direction controls, A and B buttons are there.

Since this game takes inspiration from the battle mechanics of the old Pokémon games, mainly Pokémon Red and Blue, it is just a black and white UI. That style is present throughout the UI with the double borders, the pixel text and the healthbars. It differs only by the fact that the original games had coloured and pixel art sprites which this does not.

TODO MENTION ACCESSABILITY

In terms of usability, I think having a very basic set of buttons makes it simple and accessible for any user. The buttons are large and spaced apart, preventing accidental misclicks too. The high contrast between the buttons and the "case" colour makes the buttons stand out. Pressing the buttons gives quick and intuitive feedback. It is a familiar layout to anyone who has played on a Game Boy device before, or similar games consoles. In addition, the buttons do a consistent action throughout: A to progress and the arrow buttons to move the cursor.

| ![Title](title_mobile.png) | ![Question](question_mobile.png) | ![Action](action_mobile.png) |
|:-:|:-:|:-:|

## Limitations and Future Improvements
_List any limitations honestly and explain what you would improve with more time._

### Limitation 1

One of the main missing features that I feel this application had was feedback for the main quiz mechanic. The purpose of this game is to familiarise users with the basics of Kotlin and Jetpack Compose, yet they have no way of knowing where they made mistakes other than the game telling them whether their answer was right or wrong. Had I had some additional time, I would have added an additional game state that highlights the correct answer and provides a brief explanation.

This would have consisted of an additional game state that appears after the question. It would display the completed game code and include some type of highlighting to indicate the correct answer. On top of this, it would include one or two lines explaining why the answer was incorrect to further reinforce the concept.

### Limitation 2

Another area which I felt was lacking was that there was only one type of quiz available, which was the one in which the user has to identify the bug in the given code example. I had plans for adding another type of question in which the user would have to select the correct missing piece of code from four different options. Unfortunately, just getting the whole game architecture implemented and writing quiz questions was too time-consuming, and creating another new system with additional questions would have taken too long to complete.

This feature would have balanced it out and made sure that the user was learning the syntax in a more practical way.

### Future Improvement 1

I think the overall button system was very messy and, given additional time, would be worthy of an overhaul. If I had more time, I would definitely improve how this is handled. I think it would be better if this system were similar to how the `GameActivity` handles state. The button press would check the current state and call a function that executes code based on it, rather than relying on a long list of messy if statements. The solution I currently have in place is barely usable for this game and would not scale well for larger applications.

It would also be interesting to implement an event listener, which is what other game engines use to detect button presses. I would definitely consider this area of the code the weakest part and, in hindsight, should have planned an architecture or researched how buttons are handled in other Kotlin applications before diving into an application that relied so heavily on them.

### Future Improvement 2