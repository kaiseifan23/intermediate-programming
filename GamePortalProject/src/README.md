I created a game portal with four games. There are the NumberGuess and WordGuess games, which store the NumberGuesser high score when finished playing. I implemented the isHighScore to do the lowest guesses. I also fixed the getUserString() making it getUserLetter() and using the feedback you gave me from the mastery pillars.

For the BuzzFeedQuiz I implemented it to also use the GameWriteable Interface and just store the last one. Furthermore, I fixed the small error checking I made in my past submission so that it now handles typing in letters at first.

For SuperStore, it was difficult at first to get it to work, but eventually by spending some time I got it to play and save the money made into the Highscore.csv.

For my SpriteGame, I worked the hardest on this. I had to implement both Runnable and GameWriteable and put the Run function in the play method so that the it would write the highscore after. I also added components to the code so that I could actually get a highscore in the first place. The user's score goes up when moving and the blocks randomly spawn faster and faster until they hit the user, ending the game.