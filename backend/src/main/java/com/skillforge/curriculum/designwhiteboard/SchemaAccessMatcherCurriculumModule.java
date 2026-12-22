package com.skillforge.curriculum.designwhiteboard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class SchemaAccessMatcherCurriculumModule {

    public record SchemaAccessMatcherScenarioSpec(
        String scenarioKey,
        String subDomainTag,
        String complexityTarget,
        String companyTrack,
        int timeBudgetMs,
        int difficultyRank,
        double masteryWeight,
        double passFloorScore,
        String diagnosticFocus
    ) {}

    public record SchemaAccessMatcherEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<SchemaAccessMatcherScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, SchemaAccessMatcherScenarioSpec> registryIndex = new LinkedHashMap<>();

    public SchemaAccessMatcherCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<SchemaAccessMatcherScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public SchemaAccessMatcherEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<SchemaAccessMatcherScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new SchemaAccessMatcherEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<SchemaAccessMatcherScenarioSpec> loadPhaseOneEntries() {
        List<SchemaAccessMatcherScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_001",
            "wide_column_partition_edgeboundary",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "CloudInfra_SchemaAccessMatcher",
            33,
            2,
            1.15,
            96.0,
            "SchemaAccessMatcherEdgeBoundary_wide_column_partition_Probe_001"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_002",
            "timeseries_bucket_faultrecovery",
            "O_N_LINEAR_SCHEMAACCESSMATCHER",
            "HyperScaleDB_SchemaAccessMatcher",
            65,
            3,
            1.3,
            91.7,
            "SchemaAccessMatcherFaultRecovery_timeseries_bucket_Probe_002"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_003",
            "graph_hop_depth_shardrebalance",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "DevProductivity_SchemaAccessMatcher",
            103,
            4,
            1.45,
            87.0,
            "SchemaAccessMatcherShardRebalance_graph_hop_depth_Probe_003"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_004",
            "inverted_fts_shard_lockcontention",
            "O_N_SQRT_N_SCHEMAACCESSMATCHER",
            "RealTimeAds_SchemaAccessMatcher",
            145,
            5,
            1.6,
            81.1,
            "SchemaAccessMatcherLockContention_inverted_fts_shard_Probe_004"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_005",
            "blob_presigned_url_invariantaudit",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "DistributedKV_SchemaAccessMatcher",
            215,
            1,
            1.75,
            72.4,
            "SchemaAccessMatcherInvariantAudit_blob_presigned_url_Probe_005"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_006",
            "wide_column_partition_failoverdrill",
            "O_1_CONST_SCHEMAACCESSMATCHER",
            "CloudInfra_SchemaAccessMatcher",
            45,
            2,
            1.9,
            91.0,
            "SchemaAccessMatcherFailoverDrill_wide_column_partition_Probe_006"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_007",
            "timeseries_bucket_productiontrace",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "HyperScaleDB_SchemaAccessMatcher",
            63,
            3,
            2.05,
            96.0,
            "SchemaAccessMatcherProductionTrace_timeseries_bucket_Probe_007"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_008",
            "graph_hop_depth_baseline",
            "O_N_LINEAR_SCHEMAACCESSMATCHER",
            "DevProductivity_SchemaAccessMatcher",
            95,
            4,
            2.2,
            93.1,
            "SchemaAccessMatcherBaseline_graph_hop_depth_Probe_008"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_009",
            "inverted_fts_shard_streamingload",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "RealTimeAds_SchemaAccessMatcher",
            133,
            5,
            1.0,
            88.4,
            "SchemaAccessMatcherStreamingLoad_inverted_fts_shard_Probe_009"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_010",
            "blob_presigned_url_scaleout",
            "O_N_SQRT_N_SCHEMAACCESSMATCHER",
            "DistributedKV_SchemaAccessMatcher",
            175,
            1,
            1.15,
            82.5,
            "SchemaAccessMatcherScaleOut_blob_presigned_url_Probe_010"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_011",
            "wide_column_partition_latencybudget",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "CloudInfra_SchemaAccessMatcher",
            245,
            2,
            1.3,
            73.8,
            "SchemaAccessMatcherLatencyBudget_wide_column_partition_Probe_011"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_012",
            "timeseries_bucket_memoryceiling",
            "O_1_CONST_SCHEMAACCESSMATCHER",
            "HyperScaleDB_SchemaAccessMatcher",
            75,
            3,
            1.45,
            92.4,
            "SchemaAccessMatcherMemoryCeiling_timeseries_bucket_Probe_012"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_013",
            "graph_hop_depth_regressioncheck",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "DevProductivity_SchemaAccessMatcher",
            93,
            4,
            1.6,
            89.4,
            "SchemaAccessMatcherRegressionCheck_graph_hop_depth_Probe_013"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_014",
            "inverted_fts_shard_zerodowntime",
            "O_N_LINEAR_SCHEMAACCESSMATCHER",
            "RealTimeAds_SchemaAccessMatcher",
            125,
            5,
            1.75,
            94.5,
            "SchemaAccessMatcherZeroDowntime_inverted_fts_shard_Probe_014"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_015",
            "blob_presigned_url_staffreview",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "DistributedKV_SchemaAccessMatcher",
            163,
            1,
            1.9,
            89.8,
            "SchemaAccessMatcherStaffReview_blob_presigned_url_Probe_015"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_016",
            "wide_column_partition_edgeboundary",
            "O_N_SQRT_N_SCHEMAACCESSMATCHER",
            "CloudInfra_SchemaAccessMatcher",
            205,
            2,
            2.05,
            83.9,
            "SchemaAccessMatcherEdgeBoundary_wide_column_partition_Probe_016"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_017",
            "timeseries_bucket_faultrecovery",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "HyperScaleDB_SchemaAccessMatcher",
            190,
            3,
            2.2,
            75.2,
            "SchemaAccessMatcherFaultRecovery_timeseries_bucket_Probe_017"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_018",
            "graph_hop_depth_shardrebalance",
            "O_1_CONST_SCHEMAACCESSMATCHER",
            "DevProductivity_SchemaAccessMatcher",
            20,
            4,
            1.0,
            93.8,
            "SchemaAccessMatcherShardRebalance_graph_hop_depth_Probe_018"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_019",
            "inverted_fts_shard_lockcontention",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "RealTimeAds_SchemaAccessMatcher",
            38,
            5,
            1.15,
            90.8,
            "SchemaAccessMatcherLockContention_inverted_fts_shard_Probe_019"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_020",
            "blob_presigned_url_invariantaudit",
            "O_N_LINEAR_SCHEMAACCESSMATCHER",
            "DistributedKV_SchemaAccessMatcher",
            70,
            1,
            1.3,
            86.1,
            "SchemaAccessMatcherInvariantAudit_blob_presigned_url_Probe_020"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_021",
            "wide_column_partition_failoverdrill",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "CloudInfra_SchemaAccessMatcher",
            108,
            2,
            1.45,
            91.2,
            "SchemaAccessMatcherFailoverDrill_wide_column_partition_Probe_021"
        ));
        return batch;
    }

    private static List<SchemaAccessMatcherScenarioSpec> loadPhaseTwoEntries() {
        List<SchemaAccessMatcherScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_022",
            "timeseries_bucket_lockcontention",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "FinTechLedger_SchemaAccessMatcher",
            215,
            3,
            1.6,
            78.0,
            "SchemaAccessMatcherLockContention_timeseries_bucket_Probe_022"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_023",
            "graph_hop_depth_invariantaudit",
            "O_1_CONST_SCHEMAACCESSMATCHER",
            "EdgeSecurity_SchemaAccessMatcher",
            45,
            4,
            1.75,
            96.0,
            "SchemaAccessMatcherInvariantAudit_graph_hop_depth_Probe_023"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_024",
            "inverted_fts_shard_failoverdrill",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "CorePlatform_SchemaAccessMatcher",
            63,
            5,
            1.9,
            93.6,
            "SchemaAccessMatcherFailoverDrill_inverted_fts_shard_Probe_024"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_025",
            "blob_presigned_url_productiontrace",
            "O_N_LINEAR_SCHEMAACCESSMATCHER",
            "AutonomousML_SchemaAccessMatcher",
            95,
            1,
            2.05,
            88.9,
            "SchemaAccessMatcherProductionTrace_blob_presigned_url_Probe_025"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_026",
            "wide_column_partition_baseline",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "StreamIngest_SchemaAccessMatcher",
            133,
            2,
            2.2,
            84.2,
            "SchemaAccessMatcherBaseline_wide_column_partition_Probe_026"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_027",
            "timeseries_bucket_streamingload",
            "O_N_SQRT_N_SCHEMAACCESSMATCHER",
            "FinTechLedger_SchemaAccessMatcher",
            175,
            3,
            1.0,
            78.3,
            "SchemaAccessMatcherStreamingLoad_timeseries_bucket_Probe_027"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_028",
            "graph_hop_depth_scaleout",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "EdgeSecurity_SchemaAccessMatcher",
            245,
            4,
            1.15,
            79.4,
            "SchemaAccessMatcherScaleOut_graph_hop_depth_Probe_028"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_029",
            "inverted_fts_shard_latencybudget",
            "O_1_CONST_SCHEMAACCESSMATCHER",
            "CorePlatform_SchemaAccessMatcher",
            75,
            5,
            1.3,
            96.0,
            "SchemaAccessMatcherLatencyBudget_inverted_fts_shard_Probe_029"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_030",
            "blob_presigned_url_memoryceiling",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "AutonomousML_SchemaAccessMatcher",
            93,
            1,
            1.45,
            95.0,
            "SchemaAccessMatcherMemoryCeiling_blob_presigned_url_Probe_030"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_031",
            "wide_column_partition_regressioncheck",
            "O_N_LINEAR_SCHEMAACCESSMATCHER",
            "StreamIngest_SchemaAccessMatcher",
            125,
            2,
            1.6,
            90.3,
            "SchemaAccessMatcherRegressionCheck_wide_column_partition_Probe_031"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_032",
            "timeseries_bucket_zerodowntime",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "FinTechLedger_SchemaAccessMatcher",
            163,
            3,
            1.75,
            85.6,
            "SchemaAccessMatcherZeroDowntime_timeseries_bucket_Probe_032"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_033",
            "graph_hop_depth_staffreview",
            "O_N_SQRT_N_SCHEMAACCESSMATCHER",
            "EdgeSecurity_SchemaAccessMatcher",
            205,
            4,
            1.9,
            79.7,
            "SchemaAccessMatcherStaffReview_graph_hop_depth_Probe_033"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_034",
            "inverted_fts_shard_edgeboundary",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "CorePlatform_SchemaAccessMatcher",
            190,
            5,
            2.05,
            71.0,
            "SchemaAccessMatcherEdgeBoundary_inverted_fts_shard_Probe_034"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_035",
            "blob_presigned_url_faultrecovery",
            "O_1_CONST_SCHEMAACCESSMATCHER",
            "AutonomousML_SchemaAccessMatcher",
            20,
            1,
            2.2,
            96.0,
            "SchemaAccessMatcherFaultRecovery_blob_presigned_url_Probe_035"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_036",
            "wide_column_partition_shardrebalance",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "StreamIngest_SchemaAccessMatcher",
            38,
            2,
            1.0,
            96.0,
            "SchemaAccessMatcherShardRebalance_wide_column_partition_Probe_036"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_037",
            "timeseries_bucket_lockcontention",
            "O_N_LINEAR_SCHEMAACCESSMATCHER",
            "FinTechLedger_SchemaAccessMatcher",
            70,
            3,
            1.15,
            91.7,
            "SchemaAccessMatcherLockContention_timeseries_bucket_Probe_037"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_038",
            "graph_hop_depth_invariantaudit",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "EdgeSecurity_SchemaAccessMatcher",
            108,
            4,
            1.3,
            87.0,
            "SchemaAccessMatcherInvariantAudit_graph_hop_depth_Probe_038"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_039",
            "inverted_fts_shard_failoverdrill",
            "O_N_SQRT_N_SCHEMAACCESSMATCHER",
            "CorePlatform_SchemaAccessMatcher",
            150,
            5,
            1.45,
            81.1,
            "SchemaAccessMatcherFailoverDrill_inverted_fts_shard_Probe_039"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_040",
            "blob_presigned_url_productiontrace",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "AutonomousML_SchemaAccessMatcher",
            220,
            1,
            1.6,
            72.4,
            "SchemaAccessMatcherProductionTrace_blob_presigned_url_Probe_040"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_041",
            "wide_column_partition_baseline",
            "O_1_CONST_SCHEMAACCESSMATCHER",
            "StreamIngest_SchemaAccessMatcher",
            50,
            2,
            1.75,
            91.0,
            "SchemaAccessMatcherBaseline_wide_column_partition_Probe_041"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_042",
            "timeseries_bucket_streamingload",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "FinTechLedger_SchemaAccessMatcher",
            68,
            3,
            1.9,
            96.0,
            "SchemaAccessMatcherStreamingLoad_timeseries_bucket_Probe_042"
        ));
        return batch;
    }

    private static List<SchemaAccessMatcherScenarioSpec> loadPhaseThreeEntries() {
        List<SchemaAccessMatcherScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_043",
            "graph_hop_depth_productiontrace",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "RealTimeAds_SchemaAccessMatcher",
            133,
            4,
            2.05,
            89.8,
            "SchemaAccessMatcherProductionTrace_graph_hop_depth_Probe_043"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_044",
            "inverted_fts_shard_baseline",
            "O_N_SQRT_N_SCHEMAACCESSMATCHER",
            "DistributedKV_SchemaAccessMatcher",
            175,
            5,
            2.2,
            83.9,
            "SchemaAccessMatcherBaseline_inverted_fts_shard_Probe_044"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_045",
            "blob_presigned_url_streamingload",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "CloudInfra_SchemaAccessMatcher",
            245,
            1,
            1.0,
            75.2,
            "SchemaAccessMatcherStreamingLoad_blob_presigned_url_Probe_045"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_046",
            "wide_column_partition_scaleout",
            "O_1_CONST_SCHEMAACCESSMATCHER",
            "HyperScaleDB_SchemaAccessMatcher",
            75,
            2,
            1.15,
            93.8,
            "SchemaAccessMatcherScaleOut_wide_column_partition_Probe_046"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_047",
            "timeseries_bucket_latencybudget",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "DevProductivity_SchemaAccessMatcher",
            93,
            3,
            1.3,
            90.8,
            "SchemaAccessMatcherLatencyBudget_timeseries_bucket_Probe_047"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_048",
            "graph_hop_depth_memoryceiling",
            "O_N_LINEAR_SCHEMAACCESSMATCHER",
            "RealTimeAds_SchemaAccessMatcher",
            125,
            4,
            1.45,
            86.1,
            "SchemaAccessMatcherMemoryCeiling_graph_hop_depth_Probe_048"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_049",
            "inverted_fts_shard_regressioncheck",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "DistributedKV_SchemaAccessMatcher",
            163,
            5,
            1.6,
            91.2,
            "SchemaAccessMatcherRegressionCheck_inverted_fts_shard_Probe_049"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_050",
            "blob_presigned_url_zerodowntime",
            "O_N_SQRT_N_SCHEMAACCESSMATCHER",
            "CloudInfra_SchemaAccessMatcher",
            205,
            1,
            1.75,
            85.3,
            "SchemaAccessMatcherZeroDowntime_blob_presigned_url_Probe_050"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_051",
            "wide_column_partition_staffreview",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "HyperScaleDB_SchemaAccessMatcher",
            190,
            2,
            1.9,
            76.6,
            "SchemaAccessMatcherStaffReview_wide_column_partition_Probe_051"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_052",
            "timeseries_bucket_edgeboundary",
            "O_1_CONST_SCHEMAACCESSMATCHER",
            "DevProductivity_SchemaAccessMatcher",
            20,
            3,
            2.05,
            95.2,
            "SchemaAccessMatcherEdgeBoundary_timeseries_bucket_Probe_052"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_053",
            "graph_hop_depth_faultrecovery",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "RealTimeAds_SchemaAccessMatcher",
            38,
            4,
            2.2,
            92.2,
            "SchemaAccessMatcherFaultRecovery_graph_hop_depth_Probe_053"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_054",
            "inverted_fts_shard_shardrebalance",
            "O_N_LINEAR_SCHEMAACCESSMATCHER",
            "DistributedKV_SchemaAccessMatcher",
            70,
            5,
            1.0,
            87.5,
            "SchemaAccessMatcherShardRebalance_inverted_fts_shard_Probe_054"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_055",
            "blob_presigned_url_lockcontention",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "CloudInfra_SchemaAccessMatcher",
            108,
            1,
            1.15,
            82.8,
            "SchemaAccessMatcherLockContention_blob_presigned_url_Probe_055"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_056",
            "wide_column_partition_invariantaudit",
            "O_N_SQRT_N_SCHEMAACCESSMATCHER",
            "HyperScaleDB_SchemaAccessMatcher",
            150,
            2,
            1.3,
            86.7,
            "SchemaAccessMatcherInvariantAudit_wide_column_partition_Probe_056"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_057",
            "timeseries_bucket_failoverdrill",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "DevProductivity_SchemaAccessMatcher",
            220,
            3,
            1.45,
            78.0,
            "SchemaAccessMatcherFailoverDrill_timeseries_bucket_Probe_057"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_058",
            "graph_hop_depth_productiontrace",
            "O_1_CONST_SCHEMAACCESSMATCHER",
            "RealTimeAds_SchemaAccessMatcher",
            50,
            4,
            1.6,
            96.0,
            "SchemaAccessMatcherProductionTrace_graph_hop_depth_Probe_058"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_059",
            "inverted_fts_shard_baseline",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "DistributedKV_SchemaAccessMatcher",
            68,
            5,
            1.75,
            93.6,
            "SchemaAccessMatcherBaseline_inverted_fts_shard_Probe_059"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_060",
            "blob_presigned_url_streamingload",
            "O_N_LINEAR_SCHEMAACCESSMATCHER",
            "CloudInfra_SchemaAccessMatcher",
            100,
            1,
            1.9,
            88.9,
            "SchemaAccessMatcherStreamingLoad_blob_presigned_url_Probe_060"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_061",
            "wide_column_partition_scaleout",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "HyperScaleDB_SchemaAccessMatcher",
            138,
            2,
            2.05,
            84.2,
            "SchemaAccessMatcherScaleOut_wide_column_partition_Probe_061"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_062",
            "timeseries_bucket_latencybudget",
            "O_N_SQRT_N_SCHEMAACCESSMATCHER",
            "DevProductivity_SchemaAccessMatcher",
            180,
            3,
            2.2,
            78.3,
            "SchemaAccessMatcherLatencyBudget_timeseries_bucket_Probe_062"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_063",
            "graph_hop_depth_memoryceiling",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "RealTimeAds_SchemaAccessMatcher",
            250,
            4,
            1.0,
            79.4,
            "SchemaAccessMatcherMemoryCeiling_graph_hop_depth_Probe_063"
        ));
        return batch;
    }

    private static List<SchemaAccessMatcherScenarioSpec> loadPhaseFourEntries() {
        List<SchemaAccessMatcherScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_064",
            "inverted_fts_shard_scaleout",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "AutonomousML_SchemaAccessMatcher",
            93,
            5,
            1.15,
            96.0,
            "SchemaAccessMatcherScaleOut_inverted_fts_shard_Probe_064"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_065",
            "blob_presigned_url_latencybudget",
            "O_N_LINEAR_SCHEMAACCESSMATCHER",
            "StreamIngest_SchemaAccessMatcher",
            125,
            1,
            1.3,
            91.7,
            "SchemaAccessMatcherLatencyBudget_blob_presigned_url_Probe_065"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_066",
            "wide_column_partition_memoryceiling",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "FinTechLedger_SchemaAccessMatcher",
            163,
            2,
            1.45,
            87.0,
            "SchemaAccessMatcherMemoryCeiling_wide_column_partition_Probe_066"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_067",
            "timeseries_bucket_regressioncheck",
            "O_N_SQRT_N_SCHEMAACCESSMATCHER",
            "EdgeSecurity_SchemaAccessMatcher",
            205,
            3,
            1.6,
            81.1,
            "SchemaAccessMatcherRegressionCheck_timeseries_bucket_Probe_067"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_068",
            "graph_hop_depth_zerodowntime",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "CorePlatform_SchemaAccessMatcher",
            190,
            4,
            1.75,
            72.4,
            "SchemaAccessMatcherZeroDowntime_graph_hop_depth_Probe_068"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_069",
            "inverted_fts_shard_staffreview",
            "O_1_CONST_SCHEMAACCESSMATCHER",
            "AutonomousML_SchemaAccessMatcher",
            20,
            5,
            1.9,
            91.0,
            "SchemaAccessMatcherStaffReview_inverted_fts_shard_Probe_069"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_070",
            "blob_presigned_url_edgeboundary",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "StreamIngest_SchemaAccessMatcher",
            38,
            1,
            2.05,
            96.0,
            "SchemaAccessMatcherEdgeBoundary_blob_presigned_url_Probe_070"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_071",
            "wide_column_partition_faultrecovery",
            "O_N_LINEAR_SCHEMAACCESSMATCHER",
            "FinTechLedger_SchemaAccessMatcher",
            70,
            2,
            2.2,
            93.1,
            "SchemaAccessMatcherFaultRecovery_wide_column_partition_Probe_071"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_072",
            "timeseries_bucket_shardrebalance",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "EdgeSecurity_SchemaAccessMatcher",
            108,
            3,
            1.0,
            88.4,
            "SchemaAccessMatcherShardRebalance_timeseries_bucket_Probe_072"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_073",
            "graph_hop_depth_lockcontention",
            "O_N_SQRT_N_SCHEMAACCESSMATCHER",
            "CorePlatform_SchemaAccessMatcher",
            150,
            4,
            1.15,
            82.5,
            "SchemaAccessMatcherLockContention_graph_hop_depth_Probe_073"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_074",
            "inverted_fts_shard_invariantaudit",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "AutonomousML_SchemaAccessMatcher",
            220,
            5,
            1.3,
            73.8,
            "SchemaAccessMatcherInvariantAudit_inverted_fts_shard_Probe_074"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_075",
            "blob_presigned_url_failoverdrill",
            "O_1_CONST_SCHEMAACCESSMATCHER",
            "StreamIngest_SchemaAccessMatcher",
            50,
            1,
            1.45,
            92.4,
            "SchemaAccessMatcherFailoverDrill_blob_presigned_url_Probe_075"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_076",
            "wide_column_partition_productiontrace",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "FinTechLedger_SchemaAccessMatcher",
            68,
            2,
            1.6,
            89.4,
            "SchemaAccessMatcherProductionTrace_wide_column_partition_Probe_076"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_077",
            "timeseries_bucket_baseline",
            "O_N_LINEAR_SCHEMAACCESSMATCHER",
            "EdgeSecurity_SchemaAccessMatcher",
            100,
            3,
            1.75,
            94.5,
            "SchemaAccessMatcherBaseline_timeseries_bucket_Probe_077"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_078",
            "graph_hop_depth_streamingload",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "CorePlatform_SchemaAccessMatcher",
            138,
            4,
            1.9,
            89.8,
            "SchemaAccessMatcherStreamingLoad_graph_hop_depth_Probe_078"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_079",
            "inverted_fts_shard_scaleout",
            "O_N_SQRT_N_SCHEMAACCESSMATCHER",
            "AutonomousML_SchemaAccessMatcher",
            180,
            5,
            2.05,
            83.9,
            "SchemaAccessMatcherScaleOut_inverted_fts_shard_Probe_079"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_080",
            "blob_presigned_url_latencybudget",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "StreamIngest_SchemaAccessMatcher",
            250,
            1,
            2.2,
            75.2,
            "SchemaAccessMatcherLatencyBudget_blob_presigned_url_Probe_080"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_081",
            "wide_column_partition_memoryceiling",
            "O_1_CONST_SCHEMAACCESSMATCHER",
            "FinTechLedger_SchemaAccessMatcher",
            80,
            2,
            1.0,
            93.8,
            "SchemaAccessMatcherMemoryCeiling_wide_column_partition_Probe_081"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_082",
            "timeseries_bucket_regressioncheck",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "EdgeSecurity_SchemaAccessMatcher",
            98,
            3,
            1.15,
            90.8,
            "SchemaAccessMatcherRegressionCheck_timeseries_bucket_Probe_082"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_083",
            "graph_hop_depth_zerodowntime",
            "O_N_LINEAR_SCHEMAACCESSMATCHER",
            "CorePlatform_SchemaAccessMatcher",
            130,
            4,
            1.3,
            86.1,
            "SchemaAccessMatcherZeroDowntime_graph_hop_depth_Probe_083"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_084",
            "inverted_fts_shard_staffreview",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "AutonomousML_SchemaAccessMatcher",
            168,
            5,
            1.45,
            91.2,
            "SchemaAccessMatcherStaffReview_inverted_fts_shard_Probe_084"
        ));
        return batch;
    }

    private static List<SchemaAccessMatcherScenarioSpec> loadPhaseFiveEntries() {
        List<SchemaAccessMatcherScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_085",
            "blob_presigned_url_regressioncheck",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "HyperScaleDB_SchemaAccessMatcher",
            190,
            1,
            1.6,
            78.0,
            "SchemaAccessMatcherRegressionCheck_blob_presigned_url_Probe_085"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_086",
            "wide_column_partition_zerodowntime",
            "O_1_CONST_SCHEMAACCESSMATCHER",
            "DevProductivity_SchemaAccessMatcher",
            20,
            2,
            1.75,
            96.0,
            "SchemaAccessMatcherZeroDowntime_wide_column_partition_Probe_086"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_087",
            "timeseries_bucket_staffreview",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "RealTimeAds_SchemaAccessMatcher",
            38,
            3,
            1.9,
            93.6,
            "SchemaAccessMatcherStaffReview_timeseries_bucket_Probe_087"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_088",
            "graph_hop_depth_edgeboundary",
            "O_N_LINEAR_SCHEMAACCESSMATCHER",
            "DistributedKV_SchemaAccessMatcher",
            70,
            4,
            2.05,
            88.9,
            "SchemaAccessMatcherEdgeBoundary_graph_hop_depth_Probe_088"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_089",
            "inverted_fts_shard_faultrecovery",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "CloudInfra_SchemaAccessMatcher",
            108,
            5,
            2.2,
            84.2,
            "SchemaAccessMatcherFaultRecovery_inverted_fts_shard_Probe_089"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_090",
            "blob_presigned_url_shardrebalance",
            "O_N_SQRT_N_SCHEMAACCESSMATCHER",
            "HyperScaleDB_SchemaAccessMatcher",
            150,
            1,
            1.0,
            78.3,
            "SchemaAccessMatcherShardRebalance_blob_presigned_url_Probe_090"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_091",
            "wide_column_partition_lockcontention",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "DevProductivity_SchemaAccessMatcher",
            220,
            2,
            1.15,
            79.4,
            "SchemaAccessMatcherLockContention_wide_column_partition_Probe_091"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_092",
            "timeseries_bucket_invariantaudit",
            "O_1_CONST_SCHEMAACCESSMATCHER",
            "RealTimeAds_SchemaAccessMatcher",
            50,
            3,
            1.3,
            96.0,
            "SchemaAccessMatcherInvariantAudit_timeseries_bucket_Probe_092"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_093",
            "graph_hop_depth_failoverdrill",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "DistributedKV_SchemaAccessMatcher",
            68,
            4,
            1.45,
            95.0,
            "SchemaAccessMatcherFailoverDrill_graph_hop_depth_Probe_093"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_094",
            "inverted_fts_shard_productiontrace",
            "O_N_LINEAR_SCHEMAACCESSMATCHER",
            "CloudInfra_SchemaAccessMatcher",
            100,
            5,
            1.6,
            90.3,
            "SchemaAccessMatcherProductionTrace_inverted_fts_shard_Probe_094"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_095",
            "blob_presigned_url_baseline",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "HyperScaleDB_SchemaAccessMatcher",
            138,
            1,
            1.75,
            85.6,
            "SchemaAccessMatcherBaseline_blob_presigned_url_Probe_095"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_096",
            "wide_column_partition_streamingload",
            "O_N_SQRT_N_SCHEMAACCESSMATCHER",
            "DevProductivity_SchemaAccessMatcher",
            180,
            2,
            1.9,
            79.7,
            "SchemaAccessMatcherStreamingLoad_wide_column_partition_Probe_096"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_097",
            "timeseries_bucket_scaleout",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "RealTimeAds_SchemaAccessMatcher",
            250,
            3,
            2.05,
            71.0,
            "SchemaAccessMatcherScaleOut_timeseries_bucket_Probe_097"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_098",
            "graph_hop_depth_latencybudget",
            "O_1_CONST_SCHEMAACCESSMATCHER",
            "DistributedKV_SchemaAccessMatcher",
            80,
            4,
            2.2,
            96.0,
            "SchemaAccessMatcherLatencyBudget_graph_hop_depth_Probe_098"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_099",
            "inverted_fts_shard_memoryceiling",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "CloudInfra_SchemaAccessMatcher",
            98,
            5,
            1.0,
            96.0,
            "SchemaAccessMatcherMemoryCeiling_inverted_fts_shard_Probe_099"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_100",
            "blob_presigned_url_regressioncheck",
            "O_N_LINEAR_SCHEMAACCESSMATCHER",
            "HyperScaleDB_SchemaAccessMatcher",
            130,
            1,
            1.15,
            91.7,
            "SchemaAccessMatcherRegressionCheck_blob_presigned_url_Probe_100"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_wide_column_partition_101",
            "wide_column_partition_zerodowntime",
            "O_N_LOG_N_SCHEMAACCESSMATCHER",
            "DevProductivity_SchemaAccessMatcher",
            168,
            2,
            1.3,
            87.0,
            "SchemaAccessMatcherZeroDowntime_wide_column_partition_Probe_101"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_timeseries_bucket_102",
            "timeseries_bucket_staffreview",
            "O_N_SQRT_N_SCHEMAACCESSMATCHER",
            "RealTimeAds_SchemaAccessMatcher",
            125,
            3,
            1.45,
            81.1,
            "SchemaAccessMatcherStaffReview_timeseries_bucket_Probe_102"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_graph_hop_depth_103",
            "graph_hop_depth_edgeboundary",
            "O_N_2_QUAD_SCHEMAACCESSMATCHER",
            "DistributedKV_SchemaAccessMatcher",
            195,
            4,
            1.6,
            72.4,
            "SchemaAccessMatcherEdgeBoundary_graph_hop_depth_Probe_103"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_inverted_fts_shard_104",
            "inverted_fts_shard_faultrecovery",
            "O_1_CONST_SCHEMAACCESSMATCHER",
            "CloudInfra_SchemaAccessMatcher",
            25,
            5,
            1.75,
            91.0,
            "SchemaAccessMatcherFaultRecovery_inverted_fts_shard_Probe_104"
        ));
        batch.add(new SchemaAccessMatcherScenarioSpec(
            "schema_access_matcher_blob_presigned_url_105",
            "blob_presigned_url_shardrebalance",
            "O_LOG_N_SCHEMAACCESSMATCHER",
            "HyperScaleDB_SchemaAccessMatcher",
            43,
            1,
            1.9,
            96.0,
            "SchemaAccessMatcherShardRebalance_blob_presigned_url_Probe_105"
        ));
        return batch;
    }

    public double computeSchemaAccessMatcherWideColumnPartitionMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SchemaAccessMatcher.wide_column_partition");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSchemaAccessMatcherTimeseriesBucketMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SchemaAccessMatcher.timeseries_bucket");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSchemaAccessMatcherGraphHopDepthMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SchemaAccessMatcher.graph_hop_depth");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSchemaAccessMatcherInvertedFtsShardMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SchemaAccessMatcher.inverted_fts_shard");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSchemaAccessMatcherBlobPresignedUrlMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SchemaAccessMatcher.blob_presigned_url");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
