import { requireOptionalNativeModule } from 'expo-modules-core';

type ExpoIsZoomedNativeModule = {
  isZoomedDisplay: () => boolean;
  getDeviceModel: () => string;
};

const nativeModule = requireOptionalNativeModule<ExpoIsZoomedNativeModule>('ExpoIsZoomed');

function unavailableModuleError(methodName: keyof ExpoIsZoomedNativeModule): never {
  throw new Error(
    `Native module 'ExpoIsZoomed' is unavailable while calling '${String(methodName)}'. ` +
      `If you are using Expo Go, this custom native module is not included there. ` +
      `Create a development build (or prebuild/run native) and rebuild the app after installing the package.`
  );
}

const ExpoIsZoomedModule: ExpoIsZoomedNativeModule = {
  isZoomedDisplay() {
    if (!nativeModule) unavailableModuleError('isZoomedDisplay');
    return nativeModule.isZoomedDisplay();
  },
  getDeviceModel() {
    if (!nativeModule) unavailableModuleError('getDeviceModel');
    return nativeModule.getDeviceModel();
  },
};

export default ExpoIsZoomedModule;
