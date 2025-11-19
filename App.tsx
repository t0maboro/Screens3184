import React from 'react';
import {Alert, StyleSheet, View} from 'react-native';
import CustomComponent from './specs/CustomNativeComponent';

function App(): React.JSX.Element {
  return (
    <View style={styles.container}>
      <CustomComponent
        style={styles.component}
        onNativeLayout={event => {
        console.log(
          `Received tabBarHeight on JS side ${event.nativeEvent.tabBarHeight}`,
        );
      }}
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    alignItems: 'center',
    alignContent: 'center',
  },
  component: {
    width: '100%',
    height: '100%',
  },
});

export default App;
