package com.automation.core.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Handles Step Helper.
 */
public final class Step {
    private static final Logger LOGGER = LogManager.getLogger(Step.class.getSimpleName());

    /**
     * Initializes an instance of {@link Step}.
     */
    private Step(){
        // Default constructor.
    }

    /**
     * Writes line in Testrail.
     * @param line for write at Testrail.
     */
    public static void writeStep(String line){
        LOGGER.info(line);
    }
}
