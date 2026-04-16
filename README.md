# expo-is-zoomed

Expo module to detect zoomed display and device utilities (isZoomedDisplay, getDeviceModel, getCpuUsage, getMemoryUsage, deleteDirectory).

# API documentation

- [Documentation for the main branch](https://github.com/expo/expo/blob/main/docs/pages/versions/unversioned/sdk/is-zoomed.md)
- [Documentation for the latest stable release](https://docs.expo.dev/versions/latest/sdk/is-zoomed/)

# Installation in managed Expo projects

For [managed](https://docs.expo.dev/archive/managed-vs-bare/) Expo projects, please follow the installation instructions in the [API documentation for the latest stable release](#api-documentation). If you follow the link and there is no documentation available then this library is not yet usable within managed projects &mdash; it is likely to be included in an upcoming Expo SDK release.

# Installation in bare React Native projects

For bare React Native projects, you must ensure that you have [installed and configured the `expo` package](https://docs.expo.dev/bare/installing-expo-modules/) before continuing.

### Add the package to your npm dependencies

```
npm install expo-is-zoomed
```

### Configure for iOS

Run `npx pod-install` after installing the npm package.


### Configure for Android


## Troubleshooting

### Error: Cannot find native module 'ExpoIsZoomed'

This module contains native iOS/Android code and is **not available in Expo Go**.

Use a development build instead:

```bash
npx expo prebuild
npx expo run:ios
# or
npx expo run:android
```

If your app is bare React Native, ensure you run:

```bash
npx pod-install
```

Then fully rebuild the app after installing/updating the package.


# Contributing

Contributions are very welcome! Please refer to guidelines described in the [contributing guide]( https://github.com/expo/expo#contributing).
