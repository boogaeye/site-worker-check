# Workers and faces: 1:1 verify

Compares a live capture with one reference photo for the worker and says pass or fail, with the reason.

- [Setup](#setup)
- [Questions](#questions)
- [Files](#files)

## Setup

- [ ] `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- [ ] Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`).
- [ ] Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
- [ ] Plug in an arm64 phone and run the `app` configuration.
- [ ] Pick a reference photo and a live photo; the result shows up under the buttons.

## Questions

### What about hard hats?

Hard hats are fine, the engine mostly needs the face. Hoods and balaclavas are the problem in winter.

### Is the score comparable between phones?

Roughly, but camera quality shifts it. Tune your threshold on the handsets you will really deploy.

### Does it need internet?

Not for the face check. Recognition and liveness run on the phone through the FaceOnLive SDK. Nothing in this project makes a network call.

### Is this production ready?

Still being filled in. The roadmap below is what I intend to do next.

## Files

- `App.kt`
- `FaceSdk.kt`
- `MainActivity.kt`
- `Policy.kt`
- `Ui.kt`
- `Verifier.kt`

Related: [idv-agent](https://github.com/faceonlive/idv-agent) runs ID document reading, liveness and 1:1 matching end to end if you want more than the on-device check.
