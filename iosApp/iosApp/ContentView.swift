import SwiftUI
import Shared

struct ContentView: View {
    @State private var target = ""
    @State private var guess = ""
    @State private var result: [String] = []
    let core = PuzzleCore()

    var body: some View {
        VStack(spacing: 20) {
            TextField("Target word", text: $target)
                .textFieldStyle(.roundedBorder)
                .textInputAutocapitalization(.characters)

            TextField("Your guess", text: $guess)
                .textFieldStyle(.roundedBorder)
                .textInputAutocapitalization(.characters)

            Button("Evaluate") {
                let res = core.evaluateGuess(target: target, guess: guess)
                result = res.map { "\($0)" }
            }
            .buttonStyle(.borderedProminent)

            if !result.isEmpty {
                Text("Result: \(result.joined(separator: ", "))")
            }

            Spacer()
        }
        .padding()
    }
}
