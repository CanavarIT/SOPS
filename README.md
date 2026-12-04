# SOPS: Doom source ports as Android `.so` libraries

Prebuilt Android native libraries (`arm64-v8a`) of popular Doom source ports,
built with the Android NDK and CMake. Drop them into an app's `jniLibs/` and
launch them through SDL2's `SDLActivity` (or JNI for doomgeneric).

## Contents

| Folder          | Port                 | Library            | Entry point | Upstream |
|-----------------|----------------------|--------------------|-------------|----------|
| `Doomgeneric/`  | doomgeneric          | `libdoom.so`       | JNI         | https://github.com/ozkl/doomgeneric |
| `choc-doom/`    | Chocolate Doom 3.1.1 | `libmain.so`       | `SDL_main`  | https://github.com/chocolate-doom/chocolate-doom (commit `a2dfd51`) |
| `crispy-doom/`  | Crispy Doom 7.2.0    | `libcrispydoom.so` | `SDL_main`  | https://github.com/fabiangreffrath/crispy-doom |
| `prboom/`       | PrBoom+ 2.6.66       | `libprboomplus.so` | `SDL_main`  | https://github.com/coelckers/prboom-plus (commit `9695151`) |

The SDL-based ports share the same SDL libraries: `libSDL2.so`,
`libSDL2_mixer.so` (WAV only) and `libSDL2_net.so`.
`prboom/` additionally ships `prboom-plus.wad`, the engine's internal data
file, which PrBoom+ needs at startup.

## Build environment

- Android NDK r29 (`29.0.14033849`), clang 21, native `linux-arm64` toolchain
- CMake 3.31.6 + Ninja
- ABI `arm64-v8a`, platform `android-24`, `Release`
- SDL2 (SDL2 branch), SDL2_mixer 2.9.0, SDL2_net 2.5.0
- Built directly on an Android device, in a terminal

Notes:
- Chocolate Doom, Crispy Doom and PrBoom+ are built from **unmodified upstream
  sources**. Only the CMake files are custom (`config.h` is generated from the
  upstream `config.h.cin` template).
- Crispy Doom is built with `CRISPY_TRUECOLOR` enabled.
- PrBoom+ is built without OpenGL and without optional codecs/libraries
  (PCRE, MAD, FluidSynth, DUMB, Vorbis, PortMidi, ALSA, SDL2_image).
- doomgeneric uses a custom platform layer, `doomgeneric_android.c`, with JNI
  functions for init, tick, key input and frame copy (package
  `com.example.doom`, class `DoomNative`).

## Using the SDL-based ports

1. Copy the `.so` files to `app/src/main/jniLibs/arm64-v8a/`.
2. Copy SDL's Java files (`org/libsdl/app/*.java`) from the SDL2 sources
   (`android-project/app/src/main/java/org/libsdl/app/`) into your project.
3. Subclass `SDLActivity`. The port's library must be **last** in the list:

        public class CrispyActivity extends org.libsdl.app.SDLActivity {
            @Override protected String[] getLibraries() {
                return new String[] {"SDL2", "SDL2_mixer", "SDL2_net", "crispydoom"};
            }
            @Override protected String[] getArguments() {
                return new String[] {"-iwad", getFilesDir() + "/doom1.wad"};
            }
        }

Library names for `getLibraries()`: `main` (Chocolate Doom), `crispydoom`,
`prboomplus`. Different names let several ports live in one app and share the
SDL libraries.

For PrBoom+, also copy `prboom-plus.wad` next to your IWAD and set
`DOOMWADDIR` (and `HOME`) to that directory before the activity starts.

## Game data (IWAD)

No game data is included. You need your own IWAD, for example the shareware
`doom1.wad` or a copy of a game you own.

## Licenses

- Doom source ports: **GNU GPL v2** (see `LICENSE`)
  - doomgeneric, Chocolate Doom, Crispy Doom, PrBoom+: see their upstream
    repositories for authors and exact terms.
- SDL2, SDL2_mixer, SDL2_net: zlib license, https://libsdl.org
- Doom and its game data belong to id Software / their respective owners.
  This project is not affiliated with or endorsed by them.

The corresponding source code for every binary is available at the upstream
repositories listed above (commits noted where known), plus the build files
in this repository.
