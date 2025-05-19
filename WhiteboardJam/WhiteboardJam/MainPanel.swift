//
//  MainPanel.swift
//  WhiteboardJam
//
//  Created by Kai Seifan on 5/8/25.
//

import Foundation
import SwiftUI
import PencilKit

struct MainPanel: View{
    @State var needsToBeCleared = false
    var body: some View{
        ZStack(alignment: .topTrailing){
            DrawingView(needsToBeCleared: $needsToBeCleared)
            VStack{
                Button(action: {
                    needsToBeCleared = true
                }) {
                    Text("New WhiteBoardJam")
                        .padding()
                        .background(Color.blue)
                        .foregroundColor(.white)
                        .cornerRadius(10)
                }
                Spacer()
            }
        }
        .edgesIgnoringSafeArea(.all)
    }
}
#Preview{
    MainPanel()
}

                
            
    
    

