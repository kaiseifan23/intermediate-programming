
//Kai Seifan

Learning and implementing the code for my WhiteboardJam game was a frustrating yet rewarding process.
It was definitely harder to implement than I thought, as I had to use multiple different functions to complete it.
Whenever I needed to know about something I would go to the apple documentation and if I needed more information,
I would use the information on the documentation as a starting point. Sources included: https://developer.apple.com/tutorials/swiftui/interfacing-with-uikit
    https://www.youtube.com/watch?v=8Xg7E9shq0U
    https://www.hackingwithswift.com/100/swiftui
    https://medium.com/@danielcrompton5/create-a-drawing-app-with-pencilkit-more-5c5a2a8a4738
    https://developer.apple.com/documentation/pencilkit
First, this could not have been possible without PencilKit, which allows users to draw with their finger or apple pencil on IOS.
I knew that I needed something like PencilKit, with all of its useful functions, to even start this project. For the WhiteboardJamApp 
file, WhiteboardJamApp (struct) conformed to the protocol App. This set the scene to pass through the MainPanel(). For the main panel,
to set up the button, I used structs like Zstack, Vstack, Button, and Text. Functions like .padding() also helped for formatting. Finally, for DrawingView, UIViewRepresentable was a protocol that allowed all of the classes and functions inside to create a drawable screen. 
I definitely failed. I failed multiple times. I failed multiple times consecutively. The UIKit wasn't working at one point. However, I persisted and I finally got it to work (Ms. Feng also helped me to switch the build environment to get it to run). The one problem I encountered towards the end was that when I tried to create a new screen the button said no tokens available. Hopefully this can be adressed later. 
Thanks.







