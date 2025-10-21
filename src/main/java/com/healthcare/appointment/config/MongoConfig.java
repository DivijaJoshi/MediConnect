package com.healthcare.appointment.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration;

/**
 * MongoDB configuration class for healthcare appointment system.
 * Configures MongoDB connection and database settings.
 * 
 * @author Healthcare Team
 * @version 1.0
 * @since 2024
 */
@Configuration
public class MongoConfig extends AbstractMongoClientConfiguration {

    /**
     * Returns the name of the MongoDB database.
     * 
     * @return the database name as String
     */
    @Override
    protected String getDatabaseName() {
        return "healthcare_db";
    }
}