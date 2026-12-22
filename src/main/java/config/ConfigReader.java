package config;

import tools.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.InputStream;
import java.util.Map;

public class ConfigReader {

    private static final Logger logger = LoggerFactory.getLogger(ConfigReader.class) ;
    private static final String CONFIG_FILE = "env/envionemntConfig.json" ;
    public static RootConfig config ;

    static {
        loadConfiguration();
    }

    private static void loadConfiguration(){
        try(InputStream stream = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {

            if(stream == null ){
                // logger
                System.err.println("config file is not found"); // need to replace by logger
                logger.error("config file is not found");
                throw new RuntimeException("Configuration file - envionemntConfig.json is not found") ;
            }
            ObjectMapper mapper = new ObjectMapper();
            config = mapper.readValue(stream, RootConfig.class);
            logger.info("Configuration is loaded successfully");

        } catch (Exception e) {
            logger.error("Failed to load the configuration from environmentConfig file");
            throw new RuntimeException("Configuration loading failed", e);
        }
    }

    public static EnvironmentConfig getActiveEnvironment(){
        String runtime = System.getProperty("env") ; // env is the parameter in run configuration | env = Stage
        String selectedEnv  = (runtime != null) ? runtime : config.getDefaultEnv() ;
        logger.info("Selected environment is " + selectedEnv); // logger

        Map<String,EnvironmentConfig> environments  =  config.getEnvironment();

        EnvironmentConfig environmentConfig = getActiveEnvironmentOrNull(environments, selectedEnv );

        if(environmentConfig == null)
        {
            logger.error("Environment is not found in configuration, for "+ selectedEnv
                    + "and the available environments are " + environments.keySet() );
        }
        else {
            logger.info("Environment is successfully loaded for selected environment - " + selectedEnv);// logger
        }
        return environmentConfig ;
    }

    public static EnvironmentConfig getActiveEnvironmentOrNull (Map<String,EnvironmentConfig> environments, String envName ){
        if(environments == null || environments.isEmpty()){
            logger.error("Environments map is null or empty"); // logger
            return null ;
        }
        EnvironmentConfig env = environments.get(envName) ;

        if(env == null)
        {
            logger.error("Environment is not found for" + envName); // logger
        }
        return env ;
    }
}
