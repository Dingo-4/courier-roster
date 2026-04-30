# courier-roster — enrol and identify for couriers

Keeps a small on-device gallery of couriers: enrol someone once, then ask who is this for any photo.

- [Setup](#setup)
- [Questions](#questions)
- [Files](#files)

## Setup

- **SDK:** `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
- **Licence:** Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`).
- **Build:** Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24.
- **Device:** Use a physical device; liveness needs a real camera.
- **Try it:** Enrol one person from a photo, then use *Who is this?* with a different photo of them.

## Questions

### Does it need a backend?

Not to decide. You only need one if you want the handoff recorded centrally, which is what the sync project does.

### How many people can it hold?

Thousands is normal. The limit is how long you will wait for a search on your slowest phone.

### Does it need internet?

Not for the face check. Recognition and liveness run on the phone through the FaceOnLive SDK. Nothing in this project makes a network call.

### Is this production ready?

Work in progress. Things move around between releases.

## Files

- `App.kt`
- `FaceSdk.kt`
- `MainActivity.kt`
- `PeopleRepo.kt`
- `Policy.kt`
- `Ui.kt`

Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for.
