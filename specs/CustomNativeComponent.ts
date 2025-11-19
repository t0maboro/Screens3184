import type {
  CodegenTypes,
  HostComponent,
  ViewProps,
} from 'react-native';
import {codegenNativeComponent} from 'react-native';
import {
  DirectEventHandler,
  Int32,
} from 'react-native/Libraries/Types/CodegenTypes';

type NativeLayoutEvent = Readonly<{
  tabBarHeight: Int32;
}>;

export interface NativeProps extends ViewProps {
  onNativeLayout?: DirectEventHandler<NativeLayoutEvent>;
}

export default codegenNativeComponent<NativeProps>(
  'CustomNativeComponent',
) as HostComponent<NativeProps>;
