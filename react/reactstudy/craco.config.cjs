module.exports = {
  style: {
    sass: {
      loaderOptions: {
        implementation: require('sass'),
        sassOptions: {
          api: 'modern',
          quietDeps: true,
          silenceDeprecations: ['legacy-js-api', 'import', 'global-builtin'],
        },
      },
    },
  },
  devServer: (devServerConfig) => {
    delete devServerConfig.onBeforeSetupMiddleware;
    delete devServerConfig.onAfterSetupMiddleware;

    return devServerConfig;
  },
};
