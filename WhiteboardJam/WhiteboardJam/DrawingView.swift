//
//  DrawingView.swift
//  WhiteboardJam
//
//  Created by Kai Seifan on 5/18/25.
//

import Foundation
import SwiftUI
import PencilKit
import UIKit

struct DrawingView: UIViewRepresentable{
    @Binding var needsToBeCleared: Bool
    
    typealias UIViewType = PKCanvasView
    
    func makeUIView(context: UIViewRepresentableContext<DrawingView>) -> PKCanvasView {
        let canvasView = PKCanvasView()
        let toolPicker = PKToolPicker()
        
        canvasView.drawingPolicy = .anyInput
        toolPicker.setVisible(true, forFirstResponder: canvasView)
        toolPicker.addObserver(canvasView)
        canvasView.becomeFirstResponder()
        
        return canvasView
    }
    func updateUIView(_ uiView: PKCanvasView, context: Context) {
        if needsToBeCleared{
            uiView.drawing = PKDrawing()
            DispatchQueue.main.async {
                self.needsToBeCleared = false
            }

        }
        
    }
}

