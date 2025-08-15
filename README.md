# Denon Control

A simple Android remote control app for older Denon AVR receivers that works on modern Android versions.

## Background

The official Denon app for older AVR receivers is no longer installable on modern versions of Android. This project provides a basic replacement that can control essential functions of older Denon receivers over the network.

## Features

- Power on/off
- Volume up/down
- Input selection (CBL, DVD)
- Network-based control via TCP
- Settings to configure receiver IP address

## Compatibility

Tested with older Denon AVR receivers that support network control. Your receiver needs to be connected to the same network as your Android device.

## Installation

1. Download the latest APK from the releases page
2. Enable "Install unknown apps" for your browser or file manager in Android settings
3. Install the APK
4. Configure your receiver's IP address in the app settings

## Configuration

1. Find your Denon receiver's IP address (check your router's admin panel or the receiver's network settings)
2. Open the app and tap the Settings button
3. Enter your receiver's IP address
4. Save and return to the main screen

## Building from Source

This is a standard Android project built with Gradle:

```bash
./gradlew assembleRelease
```

The APK will be generated in `app/build/outputs/apk/release/`.

## Network Protocol

The app communicates with Denon receivers using their proprietary TCP protocol on port 23. Commands are sent as text strings followed by carriage return.

Example commands:
- Power on: `PWON\r`
- Power off: `PWSTANDBY\r`
- Volume up: `MVUP\r`
- Volume down: `MVDOWN\r`

## Disclaimer

This is a personal project shared as-is. I am not affiliated with Denon and will only maintain this project for my own personal use. Feel free to fork and modify as needed.

## License

This project is provided under the MIT License - see the LICENSE file for details.