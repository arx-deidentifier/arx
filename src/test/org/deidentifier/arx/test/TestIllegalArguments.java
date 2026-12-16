/*
 * ARX Data Anonymization Tool
 * Copyright 2012 - 2025 Fabian Prasser and contributors
 * 
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 * http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.deidentifier.arx.test;

import java.io.IOException;

import org.deidentifier.arx.ARXAnonymizer;
import org.deidentifier.arx.ARXConfiguration;
import org.deidentifier.arx.AttributeType;
import org.deidentifier.arx.AttributeType.Hierarchy;
import org.deidentifier.arx.AttributeType.Hierarchy.DefaultHierarchy;
import org.deidentifier.arx.Data;
import org.deidentifier.arx.Data.DefaultData;
import org.deidentifier.arx.criteria.DistinctLDiversity;
import org.deidentifier.arx.criteria.KAnonymity;
import org.deidentifier.arx.criteria.PopulationUniqueness;
import org.deidentifier.arx.ARXPopulationModel;
import org.deidentifier.arx.risk.RiskModelPopulationUniqueness;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

/**
 * Test cases for illegal arguments.
 *
 * @author Fabian Prasser
 * @author Florian Kohlmayer
 */
public class TestIllegalArguments extends AbstractTest {
    
    @Override
    @Before
    public void setUp() {
        super.setUp();
    }
    
    /**
     * Performs a test.
     *
     * @throws IOException
     */
    @Test
    public void testEmptyDatasetWithAttributeDefinition() throws IOException {
        try {
            final ARXAnonymizer anonymizer = new ARXAnonymizer();
            final DefaultData data = Data.create();
            data.add("age");
            DefaultHierarchy h = Hierarchy.create();
            h.add("1", "1");
            data.getDefinition().setAttributeType("age", h);
            final ARXConfiguration config = ARXConfiguration.create();
            config.addPrivacyModel(new KAnonymity(2));
            config.setSuppressionLimit(1d);
            anonymizer.anonymize(data, config);
            
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }
    
    /**
     * Performs a test.
     *
     * @throws IOException
     */
    @Test
    public void testEmptyDatasetWithoutAttributeDefinition() throws IOException {
        
        try {
            final ARXAnonymizer anonymizer = new ARXAnonymizer();
            final Data data = Data.create();
            
            final ARXConfiguration config = ARXConfiguration.create();
            config.addPrivacyModel(new KAnonymity(2));
            config.setSuppressionLimit(1d);
            anonymizer.anonymize(data, config);
            
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }
    
    /**
     * Performs a test.
     *
     * @throws IOException
     */
    @Test
    public void testEmptyDefinition() throws IOException {
        
        final ARXAnonymizer anonymizer = new ARXAnonymizer();
        try {
            final ARXConfiguration config = ARXConfiguration.create();
            config.addPrivacyModel(new KAnonymity(2));
            config.setSuppressionLimit(1.2d);
            anonymizer.anonymize(provider.getData(), config);
            
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }
    
    /**
     * Performs a test.
     *
     * @throws IOException
     */
    @Test
    public void testEmptyHierarchy() throws IOException {
        
        final ARXAnonymizer anonymizer = new ARXAnonymizer();
        final Data data = provider.getData();
        data.getDefinition().setAttributeType("age", Hierarchy.create());
        try {
            final ARXConfiguration config = ARXConfiguration.create();
            config.addPrivacyModel(new KAnonymity(2));
            config.setSuppressionLimit(1.2d);
            anonymizer.anonymize(provider.getData(), config);
            
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }
    
    /**
     * Performs a test.
     */
    @Test
    public void testHistorySize() {
        
        try {
            final ARXAnonymizer anonymizer = new ARXAnonymizer();
            anonymizer.setHistorySize(-1);
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }
    
    /**
     * Performs a test.
     *
     * @throws IOException
     */
    @Test
    public void testInvalidHierarchies() throws IOException {
        provider.createWrongDataDefinition();
        
        final ARXAnonymizer anonymizer = new ARXAnonymizer();
        
        try {
            final ARXConfiguration config = ARXConfiguration.create();
            config.addPrivacyModel(new KAnonymity(2));
            config.setSuppressionLimit(0d);
            anonymizer.anonymize(provider.getData(), config);
            
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }
    
    /**
     * Performs a test.
     *
     * @throws IOException
     */
    @Test
    public void testKRangeNegative() throws IOException {
        
        final ARXAnonymizer anonymizer = new ARXAnonymizer();
        
        try {
            final ARXConfiguration config = ARXConfiguration.create();
            config.addPrivacyModel(new KAnonymity(-1));
            config.setSuppressionLimit(0d);
            anonymizer.anonymize(provider.getData(), config);
            
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }
    
    /**
     * Performs a test.
     *
     * @throws IOException
     */
    @Test
    public void testKRangeTooLarge() throws IOException {
        
        final ARXAnonymizer anonymizer = new ARXAnonymizer();
        
        try {
            final ARXConfiguration config = ARXConfiguration.create();
            config.addPrivacyModel(new KAnonymity(8));
            config.setSuppressionLimit(0d);
            anonymizer.anonymize(provider.getData(), config);
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }
    
    /**
     * Performs a test.
     *
     * @throws IOException
     */
    @Test
    public void testKRangeZero() throws IOException {
        
        final ARXAnonymizer anonymizer = new ARXAnonymizer();
        
        try {
            final ARXConfiguration config = ARXConfiguration.create();
            config.addPrivacyModel(new KAnonymity(0));
            config.setSuppressionLimit(0d);
            anonymizer.anonymize(provider.getData(), config);
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }
    
    /**
     * Performs a test.
     *
     * @throws IOException
     */
    @Test
    public void testMaxOutliersEqualsOne() throws IOException {
        
        final ARXAnonymizer anonymizer = new ARXAnonymizer();
        
        try {
            final ARXConfiguration config = ARXConfiguration.create();
            config.addPrivacyModel(new KAnonymity(2));
            config.setSuppressionLimit(1d);
            anonymizer.anonymize(provider.getData(), config);
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }
    
    /**
     * Performs a test.
     *
     * @throws IOException
     */
    @Test
    public void testMaxOutliersNegative() throws IOException {
        
        final ARXAnonymizer anonymizer = new ARXAnonymizer();
        
        try {
            final ARXConfiguration config = ARXConfiguration.create();
            config.addPrivacyModel(new KAnonymity(2));
            config.setSuppressionLimit(-0.2d);
            anonymizer.anonymize(provider.getData(), config);
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }
    
    /**
     * Performs a test.
     *
     * @throws IOException
     */
    @Test
    public void testMaxOutliersTooLarge() throws IOException {
        
        final ARXAnonymizer anonymizer = new ARXAnonymizer();
        
        try {
            final ARXConfiguration config = ARXConfiguration.create();
            config.addPrivacyModel(new KAnonymity(2));
            config.setSuppressionLimit(1.2d);
            anonymizer.anonymize(provider.getData(), config);
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }
    
    /**
     * Performs a test.
     */
    @Test
    public void testMetric() {
        
        try {
            final ARXConfiguration config = ARXConfiguration.create();
            config.setQualityModel(null);
        } catch (final NullPointerException e) {
            return;
        }
        Assert.fail();
    }
    
    /**
     * Performs a test.
     *
     * @throws IOException
     */
    @Test
    public void testMissingHierarchyValue() throws IOException {
        provider.createDataDefinitionMissing();
        final Data data = provider.getData();
        
        final ARXAnonymizer anonymizer = new ARXAnonymizer();
        
        try {
            final ARXConfiguration config = ARXConfiguration.create();
            config.addPrivacyModel(new KAnonymity(2));
            config.setSuppressionLimit(0d);
            anonymizer.anonymize(data, config);
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }
    
    /**
     * Performs a test.
     *
     * @throws IOException
     */
    @Test
    public void testNullHierarchy() throws IOException {
        try {
            final ARXAnonymizer anonymizer = new ARXAnonymizer();
            final Data data = provider.getData();
            data.getDefinition().setAttributeType("age", (AttributeType) null);
            final ARXConfiguration config = ARXConfiguration.create();
            config.addPrivacyModel(new KAnonymity(2));
            config.setSuppressionLimit(1d);
            anonymizer.anonymize(data, config);
        } catch (final NullPointerException e) {
            return;
        }
        Assert.fail();
    }

    /**
     * Performs a test.
     */
    @Test
    public void testSnapshotSizeNegative() {
        
        try {
            final ARXAnonymizer anonymizer = new ARXAnonymizer();
            anonymizer.setMaximumSnapshotSizeDataset(-1);
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }
    
    /**
     * Performs a test.
     */
    @Test
    public void testSnapshotSizeTooLarge() {
        
        try {
            final ARXAnonymizer anonymizer = new ARXAnonymizer();
            anonymizer.setMaximumSnapshotSizeDataset(1.01d);
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }
    
    /**
     * Performs a test.
     */
    @Test
    public void testSnapshotSizeZero() {
        
        try {
            final ARXAnonymizer anonymizer = new ARXAnonymizer();
            anonymizer.setMaximumSnapshotSizeDataset(0);
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }
    
    /**
     * Performs a test.
     *
     * @throws IOException
     */
    @Test
    public void testWrongAttributeName() throws IOException {
        try {
            final ARXAnonymizer anonymizer = new ARXAnonymizer();
            final Data data = provider.getData();
            data.getDefinition().setAttributeType("age", AttributeType.QUASI_IDENTIFYING_ATTRIBUTE);
            data.getDefinition().setAttributeType("not-present", AttributeType.SENSITIVE_ATTRIBUTE);
            final ARXConfiguration config = ARXConfiguration.create();
            config.addPrivacyModel(new KAnonymity(2));
            config.addPrivacyModel(new DistinctLDiversity("not-present", 3));
            config.setSuppressionLimit(1d);
            anonymizer.anonymize(data, config);
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }

    /**
     * Performs a test.
     *
     * @throws IOException
     */
    @Test
    public void testMultipleNonMonotonicSampleBasedModels() throws IOException {

        final ARXAnonymizer anonymizer = new ARXAnonymizer();

        try {
            final ARXConfiguration config = ARXConfiguration.create();
            ARXPopulationModel population = ARXPopulationModel.create(provider.getData().getHandle().getNumRows(), 0.1d);
            config.addPrivacyModel(new PopulationUniqueness(0.05d, RiskModelPopulationUniqueness.PopulationUniquenessModel.DANKAR, population));
            config.addPrivacyModel(new PopulationUniqueness(0.05d, RiskModelPopulationUniqueness.PopulationUniquenessModel.PITMAN, population));
            config.setSuppressionLimit(1d);
            anonymizer.anonymize(provider.getData(), config);
        } catch (final IllegalArgumentException e) {
            return;
        }
        Assert.fail();
    }
}
