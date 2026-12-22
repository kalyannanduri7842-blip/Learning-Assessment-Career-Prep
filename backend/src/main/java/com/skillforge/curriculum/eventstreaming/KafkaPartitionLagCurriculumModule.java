package com.skillforge.curriculum.eventstreaming;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class KafkaPartitionLagCurriculumModule {

    public record KafkaPartitionLagScenarioSpec(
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

    public record KafkaPartitionLagEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<KafkaPartitionLagScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, KafkaPartitionLagScenarioSpec> registryIndex = new LinkedHashMap<>();

    public KafkaPartitionLagCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<KafkaPartitionLagScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public KafkaPartitionLagEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<KafkaPartitionLagScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new KafkaPartitionLagEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<KafkaPartitionLagScenarioSpec> loadPhaseOneEntries() {
        List<KafkaPartitionLagScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_001",
            "consumer_group_rebalance_edgeboundary",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "CloudInfra_KafkaPartitionLag",
            33,
            2,
            1.15,
            96.0,
            "KafkaPartitionLagEdgeBoundary_consumer_group_rebalance_Probe_001"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_002",
            "offset_commit_eos_faultrecovery",
            "O_N_LINEAR_KAFKAPARTITIONLAG",
            "HyperScaleDB_KafkaPartitionLag",
            65,
            3,
            1.3,
            91.7,
            "KafkaPartitionLagFaultRecovery_offset_commit_eos_Probe_002"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_003",
            "compacted_changelog_shardrebalance",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "DevProductivity_KafkaPartitionLag",
            103,
            4,
            1.45,
            87.0,
            "KafkaPartitionLagShardRebalance_compacted_changelog_Probe_003"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_004",
            "isr_min_ack_lockcontention",
            "O_N_SQRT_N_KAFKAPARTITIONLAG",
            "RealTimeAds_KafkaPartitionLag",
            145,
            5,
            1.6,
            81.1,
            "KafkaPartitionLagLockContention_isr_min_ack_Probe_004"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_005",
            "dlq_backoff_invariantaudit",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "DistributedKV_KafkaPartitionLag",
            215,
            1,
            1.75,
            72.4,
            "KafkaPartitionLagInvariantAudit_dlq_backoff_Probe_005"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_006",
            "consumer_group_rebalance_failoverdrill",
            "O_1_CONST_KAFKAPARTITIONLAG",
            "CloudInfra_KafkaPartitionLag",
            45,
            2,
            1.9,
            91.0,
            "KafkaPartitionLagFailoverDrill_consumer_group_rebalance_Probe_006"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_007",
            "offset_commit_eos_productiontrace",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "HyperScaleDB_KafkaPartitionLag",
            63,
            3,
            2.05,
            96.0,
            "KafkaPartitionLagProductionTrace_offset_commit_eos_Probe_007"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_008",
            "compacted_changelog_baseline",
            "O_N_LINEAR_KAFKAPARTITIONLAG",
            "DevProductivity_KafkaPartitionLag",
            95,
            4,
            2.2,
            93.1,
            "KafkaPartitionLagBaseline_compacted_changelog_Probe_008"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_009",
            "isr_min_ack_streamingload",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "RealTimeAds_KafkaPartitionLag",
            133,
            5,
            1.0,
            88.4,
            "KafkaPartitionLagStreamingLoad_isr_min_ack_Probe_009"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_010",
            "dlq_backoff_scaleout",
            "O_N_SQRT_N_KAFKAPARTITIONLAG",
            "DistributedKV_KafkaPartitionLag",
            175,
            1,
            1.15,
            82.5,
            "KafkaPartitionLagScaleOut_dlq_backoff_Probe_010"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_011",
            "consumer_group_rebalance_latencybudget",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "CloudInfra_KafkaPartitionLag",
            245,
            2,
            1.3,
            73.8,
            "KafkaPartitionLagLatencyBudget_consumer_group_rebalance_Probe_011"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_012",
            "offset_commit_eos_memoryceiling",
            "O_1_CONST_KAFKAPARTITIONLAG",
            "HyperScaleDB_KafkaPartitionLag",
            75,
            3,
            1.45,
            92.4,
            "KafkaPartitionLagMemoryCeiling_offset_commit_eos_Probe_012"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_013",
            "compacted_changelog_regressioncheck",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "DevProductivity_KafkaPartitionLag",
            93,
            4,
            1.6,
            89.4,
            "KafkaPartitionLagRegressionCheck_compacted_changelog_Probe_013"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_014",
            "isr_min_ack_zerodowntime",
            "O_N_LINEAR_KAFKAPARTITIONLAG",
            "RealTimeAds_KafkaPartitionLag",
            125,
            5,
            1.75,
            94.5,
            "KafkaPartitionLagZeroDowntime_isr_min_ack_Probe_014"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_015",
            "dlq_backoff_staffreview",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "DistributedKV_KafkaPartitionLag",
            163,
            1,
            1.9,
            89.8,
            "KafkaPartitionLagStaffReview_dlq_backoff_Probe_015"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_016",
            "consumer_group_rebalance_edgeboundary",
            "O_N_SQRT_N_KAFKAPARTITIONLAG",
            "CloudInfra_KafkaPartitionLag",
            205,
            2,
            2.05,
            83.9,
            "KafkaPartitionLagEdgeBoundary_consumer_group_rebalance_Probe_016"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_017",
            "offset_commit_eos_faultrecovery",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "HyperScaleDB_KafkaPartitionLag",
            190,
            3,
            2.2,
            75.2,
            "KafkaPartitionLagFaultRecovery_offset_commit_eos_Probe_017"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_018",
            "compacted_changelog_shardrebalance",
            "O_1_CONST_KAFKAPARTITIONLAG",
            "DevProductivity_KafkaPartitionLag",
            20,
            4,
            1.0,
            93.8,
            "KafkaPartitionLagShardRebalance_compacted_changelog_Probe_018"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_019",
            "isr_min_ack_lockcontention",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "RealTimeAds_KafkaPartitionLag",
            38,
            5,
            1.15,
            90.8,
            "KafkaPartitionLagLockContention_isr_min_ack_Probe_019"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_020",
            "dlq_backoff_invariantaudit",
            "O_N_LINEAR_KAFKAPARTITIONLAG",
            "DistributedKV_KafkaPartitionLag",
            70,
            1,
            1.3,
            86.1,
            "KafkaPartitionLagInvariantAudit_dlq_backoff_Probe_020"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_021",
            "consumer_group_rebalance_failoverdrill",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "CloudInfra_KafkaPartitionLag",
            108,
            2,
            1.45,
            91.2,
            "KafkaPartitionLagFailoverDrill_consumer_group_rebalance_Probe_021"
        ));
        return batch;
    }

    private static List<KafkaPartitionLagScenarioSpec> loadPhaseTwoEntries() {
        List<KafkaPartitionLagScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_022",
            "offset_commit_eos_lockcontention",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "FinTechLedger_KafkaPartitionLag",
            215,
            3,
            1.6,
            78.0,
            "KafkaPartitionLagLockContention_offset_commit_eos_Probe_022"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_023",
            "compacted_changelog_invariantaudit",
            "O_1_CONST_KAFKAPARTITIONLAG",
            "EdgeSecurity_KafkaPartitionLag",
            45,
            4,
            1.75,
            96.0,
            "KafkaPartitionLagInvariantAudit_compacted_changelog_Probe_023"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_024",
            "isr_min_ack_failoverdrill",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "CorePlatform_KafkaPartitionLag",
            63,
            5,
            1.9,
            93.6,
            "KafkaPartitionLagFailoverDrill_isr_min_ack_Probe_024"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_025",
            "dlq_backoff_productiontrace",
            "O_N_LINEAR_KAFKAPARTITIONLAG",
            "AutonomousML_KafkaPartitionLag",
            95,
            1,
            2.05,
            88.9,
            "KafkaPartitionLagProductionTrace_dlq_backoff_Probe_025"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_026",
            "consumer_group_rebalance_baseline",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "StreamIngest_KafkaPartitionLag",
            133,
            2,
            2.2,
            84.2,
            "KafkaPartitionLagBaseline_consumer_group_rebalance_Probe_026"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_027",
            "offset_commit_eos_streamingload",
            "O_N_SQRT_N_KAFKAPARTITIONLAG",
            "FinTechLedger_KafkaPartitionLag",
            175,
            3,
            1.0,
            78.3,
            "KafkaPartitionLagStreamingLoad_offset_commit_eos_Probe_027"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_028",
            "compacted_changelog_scaleout",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "EdgeSecurity_KafkaPartitionLag",
            245,
            4,
            1.15,
            79.4,
            "KafkaPartitionLagScaleOut_compacted_changelog_Probe_028"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_029",
            "isr_min_ack_latencybudget",
            "O_1_CONST_KAFKAPARTITIONLAG",
            "CorePlatform_KafkaPartitionLag",
            75,
            5,
            1.3,
            96.0,
            "KafkaPartitionLagLatencyBudget_isr_min_ack_Probe_029"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_030",
            "dlq_backoff_memoryceiling",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "AutonomousML_KafkaPartitionLag",
            93,
            1,
            1.45,
            95.0,
            "KafkaPartitionLagMemoryCeiling_dlq_backoff_Probe_030"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_031",
            "consumer_group_rebalance_regressioncheck",
            "O_N_LINEAR_KAFKAPARTITIONLAG",
            "StreamIngest_KafkaPartitionLag",
            125,
            2,
            1.6,
            90.3,
            "KafkaPartitionLagRegressionCheck_consumer_group_rebalance_Probe_031"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_032",
            "offset_commit_eos_zerodowntime",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "FinTechLedger_KafkaPartitionLag",
            163,
            3,
            1.75,
            85.6,
            "KafkaPartitionLagZeroDowntime_offset_commit_eos_Probe_032"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_033",
            "compacted_changelog_staffreview",
            "O_N_SQRT_N_KAFKAPARTITIONLAG",
            "EdgeSecurity_KafkaPartitionLag",
            205,
            4,
            1.9,
            79.7,
            "KafkaPartitionLagStaffReview_compacted_changelog_Probe_033"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_034",
            "isr_min_ack_edgeboundary",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "CorePlatform_KafkaPartitionLag",
            190,
            5,
            2.05,
            71.0,
            "KafkaPartitionLagEdgeBoundary_isr_min_ack_Probe_034"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_035",
            "dlq_backoff_faultrecovery",
            "O_1_CONST_KAFKAPARTITIONLAG",
            "AutonomousML_KafkaPartitionLag",
            20,
            1,
            2.2,
            96.0,
            "KafkaPartitionLagFaultRecovery_dlq_backoff_Probe_035"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_036",
            "consumer_group_rebalance_shardrebalance",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "StreamIngest_KafkaPartitionLag",
            38,
            2,
            1.0,
            96.0,
            "KafkaPartitionLagShardRebalance_consumer_group_rebalance_Probe_036"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_037",
            "offset_commit_eos_lockcontention",
            "O_N_LINEAR_KAFKAPARTITIONLAG",
            "FinTechLedger_KafkaPartitionLag",
            70,
            3,
            1.15,
            91.7,
            "KafkaPartitionLagLockContention_offset_commit_eos_Probe_037"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_038",
            "compacted_changelog_invariantaudit",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "EdgeSecurity_KafkaPartitionLag",
            108,
            4,
            1.3,
            87.0,
            "KafkaPartitionLagInvariantAudit_compacted_changelog_Probe_038"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_039",
            "isr_min_ack_failoverdrill",
            "O_N_SQRT_N_KAFKAPARTITIONLAG",
            "CorePlatform_KafkaPartitionLag",
            150,
            5,
            1.45,
            81.1,
            "KafkaPartitionLagFailoverDrill_isr_min_ack_Probe_039"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_040",
            "dlq_backoff_productiontrace",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "AutonomousML_KafkaPartitionLag",
            220,
            1,
            1.6,
            72.4,
            "KafkaPartitionLagProductionTrace_dlq_backoff_Probe_040"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_041",
            "consumer_group_rebalance_baseline",
            "O_1_CONST_KAFKAPARTITIONLAG",
            "StreamIngest_KafkaPartitionLag",
            50,
            2,
            1.75,
            91.0,
            "KafkaPartitionLagBaseline_consumer_group_rebalance_Probe_041"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_042",
            "offset_commit_eos_streamingload",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "FinTechLedger_KafkaPartitionLag",
            68,
            3,
            1.9,
            96.0,
            "KafkaPartitionLagStreamingLoad_offset_commit_eos_Probe_042"
        ));
        return batch;
    }

    private static List<KafkaPartitionLagScenarioSpec> loadPhaseThreeEntries() {
        List<KafkaPartitionLagScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_043",
            "compacted_changelog_productiontrace",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "RealTimeAds_KafkaPartitionLag",
            133,
            4,
            2.05,
            89.8,
            "KafkaPartitionLagProductionTrace_compacted_changelog_Probe_043"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_044",
            "isr_min_ack_baseline",
            "O_N_SQRT_N_KAFKAPARTITIONLAG",
            "DistributedKV_KafkaPartitionLag",
            175,
            5,
            2.2,
            83.9,
            "KafkaPartitionLagBaseline_isr_min_ack_Probe_044"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_045",
            "dlq_backoff_streamingload",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "CloudInfra_KafkaPartitionLag",
            245,
            1,
            1.0,
            75.2,
            "KafkaPartitionLagStreamingLoad_dlq_backoff_Probe_045"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_046",
            "consumer_group_rebalance_scaleout",
            "O_1_CONST_KAFKAPARTITIONLAG",
            "HyperScaleDB_KafkaPartitionLag",
            75,
            2,
            1.15,
            93.8,
            "KafkaPartitionLagScaleOut_consumer_group_rebalance_Probe_046"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_047",
            "offset_commit_eos_latencybudget",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "DevProductivity_KafkaPartitionLag",
            93,
            3,
            1.3,
            90.8,
            "KafkaPartitionLagLatencyBudget_offset_commit_eos_Probe_047"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_048",
            "compacted_changelog_memoryceiling",
            "O_N_LINEAR_KAFKAPARTITIONLAG",
            "RealTimeAds_KafkaPartitionLag",
            125,
            4,
            1.45,
            86.1,
            "KafkaPartitionLagMemoryCeiling_compacted_changelog_Probe_048"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_049",
            "isr_min_ack_regressioncheck",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "DistributedKV_KafkaPartitionLag",
            163,
            5,
            1.6,
            91.2,
            "KafkaPartitionLagRegressionCheck_isr_min_ack_Probe_049"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_050",
            "dlq_backoff_zerodowntime",
            "O_N_SQRT_N_KAFKAPARTITIONLAG",
            "CloudInfra_KafkaPartitionLag",
            205,
            1,
            1.75,
            85.3,
            "KafkaPartitionLagZeroDowntime_dlq_backoff_Probe_050"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_051",
            "consumer_group_rebalance_staffreview",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "HyperScaleDB_KafkaPartitionLag",
            190,
            2,
            1.9,
            76.6,
            "KafkaPartitionLagStaffReview_consumer_group_rebalance_Probe_051"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_052",
            "offset_commit_eos_edgeboundary",
            "O_1_CONST_KAFKAPARTITIONLAG",
            "DevProductivity_KafkaPartitionLag",
            20,
            3,
            2.05,
            95.2,
            "KafkaPartitionLagEdgeBoundary_offset_commit_eos_Probe_052"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_053",
            "compacted_changelog_faultrecovery",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "RealTimeAds_KafkaPartitionLag",
            38,
            4,
            2.2,
            92.2,
            "KafkaPartitionLagFaultRecovery_compacted_changelog_Probe_053"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_054",
            "isr_min_ack_shardrebalance",
            "O_N_LINEAR_KAFKAPARTITIONLAG",
            "DistributedKV_KafkaPartitionLag",
            70,
            5,
            1.0,
            87.5,
            "KafkaPartitionLagShardRebalance_isr_min_ack_Probe_054"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_055",
            "dlq_backoff_lockcontention",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "CloudInfra_KafkaPartitionLag",
            108,
            1,
            1.15,
            82.8,
            "KafkaPartitionLagLockContention_dlq_backoff_Probe_055"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_056",
            "consumer_group_rebalance_invariantaudit",
            "O_N_SQRT_N_KAFKAPARTITIONLAG",
            "HyperScaleDB_KafkaPartitionLag",
            150,
            2,
            1.3,
            86.7,
            "KafkaPartitionLagInvariantAudit_consumer_group_rebalance_Probe_056"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_057",
            "offset_commit_eos_failoverdrill",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "DevProductivity_KafkaPartitionLag",
            220,
            3,
            1.45,
            78.0,
            "KafkaPartitionLagFailoverDrill_offset_commit_eos_Probe_057"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_058",
            "compacted_changelog_productiontrace",
            "O_1_CONST_KAFKAPARTITIONLAG",
            "RealTimeAds_KafkaPartitionLag",
            50,
            4,
            1.6,
            96.0,
            "KafkaPartitionLagProductionTrace_compacted_changelog_Probe_058"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_059",
            "isr_min_ack_baseline",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "DistributedKV_KafkaPartitionLag",
            68,
            5,
            1.75,
            93.6,
            "KafkaPartitionLagBaseline_isr_min_ack_Probe_059"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_060",
            "dlq_backoff_streamingload",
            "O_N_LINEAR_KAFKAPARTITIONLAG",
            "CloudInfra_KafkaPartitionLag",
            100,
            1,
            1.9,
            88.9,
            "KafkaPartitionLagStreamingLoad_dlq_backoff_Probe_060"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_061",
            "consumer_group_rebalance_scaleout",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "HyperScaleDB_KafkaPartitionLag",
            138,
            2,
            2.05,
            84.2,
            "KafkaPartitionLagScaleOut_consumer_group_rebalance_Probe_061"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_062",
            "offset_commit_eos_latencybudget",
            "O_N_SQRT_N_KAFKAPARTITIONLAG",
            "DevProductivity_KafkaPartitionLag",
            180,
            3,
            2.2,
            78.3,
            "KafkaPartitionLagLatencyBudget_offset_commit_eos_Probe_062"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_063",
            "compacted_changelog_memoryceiling",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "RealTimeAds_KafkaPartitionLag",
            250,
            4,
            1.0,
            79.4,
            "KafkaPartitionLagMemoryCeiling_compacted_changelog_Probe_063"
        ));
        return batch;
    }

    private static List<KafkaPartitionLagScenarioSpec> loadPhaseFourEntries() {
        List<KafkaPartitionLagScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_064",
            "isr_min_ack_scaleout",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "AutonomousML_KafkaPartitionLag",
            93,
            5,
            1.15,
            96.0,
            "KafkaPartitionLagScaleOut_isr_min_ack_Probe_064"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_065",
            "dlq_backoff_latencybudget",
            "O_N_LINEAR_KAFKAPARTITIONLAG",
            "StreamIngest_KafkaPartitionLag",
            125,
            1,
            1.3,
            91.7,
            "KafkaPartitionLagLatencyBudget_dlq_backoff_Probe_065"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_066",
            "consumer_group_rebalance_memoryceiling",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "FinTechLedger_KafkaPartitionLag",
            163,
            2,
            1.45,
            87.0,
            "KafkaPartitionLagMemoryCeiling_consumer_group_rebalance_Probe_066"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_067",
            "offset_commit_eos_regressioncheck",
            "O_N_SQRT_N_KAFKAPARTITIONLAG",
            "EdgeSecurity_KafkaPartitionLag",
            205,
            3,
            1.6,
            81.1,
            "KafkaPartitionLagRegressionCheck_offset_commit_eos_Probe_067"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_068",
            "compacted_changelog_zerodowntime",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "CorePlatform_KafkaPartitionLag",
            190,
            4,
            1.75,
            72.4,
            "KafkaPartitionLagZeroDowntime_compacted_changelog_Probe_068"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_069",
            "isr_min_ack_staffreview",
            "O_1_CONST_KAFKAPARTITIONLAG",
            "AutonomousML_KafkaPartitionLag",
            20,
            5,
            1.9,
            91.0,
            "KafkaPartitionLagStaffReview_isr_min_ack_Probe_069"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_070",
            "dlq_backoff_edgeboundary",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "StreamIngest_KafkaPartitionLag",
            38,
            1,
            2.05,
            96.0,
            "KafkaPartitionLagEdgeBoundary_dlq_backoff_Probe_070"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_071",
            "consumer_group_rebalance_faultrecovery",
            "O_N_LINEAR_KAFKAPARTITIONLAG",
            "FinTechLedger_KafkaPartitionLag",
            70,
            2,
            2.2,
            93.1,
            "KafkaPartitionLagFaultRecovery_consumer_group_rebalance_Probe_071"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_072",
            "offset_commit_eos_shardrebalance",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "EdgeSecurity_KafkaPartitionLag",
            108,
            3,
            1.0,
            88.4,
            "KafkaPartitionLagShardRebalance_offset_commit_eos_Probe_072"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_073",
            "compacted_changelog_lockcontention",
            "O_N_SQRT_N_KAFKAPARTITIONLAG",
            "CorePlatform_KafkaPartitionLag",
            150,
            4,
            1.15,
            82.5,
            "KafkaPartitionLagLockContention_compacted_changelog_Probe_073"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_074",
            "isr_min_ack_invariantaudit",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "AutonomousML_KafkaPartitionLag",
            220,
            5,
            1.3,
            73.8,
            "KafkaPartitionLagInvariantAudit_isr_min_ack_Probe_074"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_075",
            "dlq_backoff_failoverdrill",
            "O_1_CONST_KAFKAPARTITIONLAG",
            "StreamIngest_KafkaPartitionLag",
            50,
            1,
            1.45,
            92.4,
            "KafkaPartitionLagFailoverDrill_dlq_backoff_Probe_075"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_076",
            "consumer_group_rebalance_productiontrace",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "FinTechLedger_KafkaPartitionLag",
            68,
            2,
            1.6,
            89.4,
            "KafkaPartitionLagProductionTrace_consumer_group_rebalance_Probe_076"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_077",
            "offset_commit_eos_baseline",
            "O_N_LINEAR_KAFKAPARTITIONLAG",
            "EdgeSecurity_KafkaPartitionLag",
            100,
            3,
            1.75,
            94.5,
            "KafkaPartitionLagBaseline_offset_commit_eos_Probe_077"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_078",
            "compacted_changelog_streamingload",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "CorePlatform_KafkaPartitionLag",
            138,
            4,
            1.9,
            89.8,
            "KafkaPartitionLagStreamingLoad_compacted_changelog_Probe_078"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_079",
            "isr_min_ack_scaleout",
            "O_N_SQRT_N_KAFKAPARTITIONLAG",
            "AutonomousML_KafkaPartitionLag",
            180,
            5,
            2.05,
            83.9,
            "KafkaPartitionLagScaleOut_isr_min_ack_Probe_079"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_080",
            "dlq_backoff_latencybudget",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "StreamIngest_KafkaPartitionLag",
            250,
            1,
            2.2,
            75.2,
            "KafkaPartitionLagLatencyBudget_dlq_backoff_Probe_080"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_081",
            "consumer_group_rebalance_memoryceiling",
            "O_1_CONST_KAFKAPARTITIONLAG",
            "FinTechLedger_KafkaPartitionLag",
            80,
            2,
            1.0,
            93.8,
            "KafkaPartitionLagMemoryCeiling_consumer_group_rebalance_Probe_081"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_082",
            "offset_commit_eos_regressioncheck",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "EdgeSecurity_KafkaPartitionLag",
            98,
            3,
            1.15,
            90.8,
            "KafkaPartitionLagRegressionCheck_offset_commit_eos_Probe_082"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_083",
            "compacted_changelog_zerodowntime",
            "O_N_LINEAR_KAFKAPARTITIONLAG",
            "CorePlatform_KafkaPartitionLag",
            130,
            4,
            1.3,
            86.1,
            "KafkaPartitionLagZeroDowntime_compacted_changelog_Probe_083"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_084",
            "isr_min_ack_staffreview",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "AutonomousML_KafkaPartitionLag",
            168,
            5,
            1.45,
            91.2,
            "KafkaPartitionLagStaffReview_isr_min_ack_Probe_084"
        ));
        return batch;
    }

    private static List<KafkaPartitionLagScenarioSpec> loadPhaseFiveEntries() {
        List<KafkaPartitionLagScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_085",
            "dlq_backoff_regressioncheck",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "HyperScaleDB_KafkaPartitionLag",
            190,
            1,
            1.6,
            78.0,
            "KafkaPartitionLagRegressionCheck_dlq_backoff_Probe_085"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_086",
            "consumer_group_rebalance_zerodowntime",
            "O_1_CONST_KAFKAPARTITIONLAG",
            "DevProductivity_KafkaPartitionLag",
            20,
            2,
            1.75,
            96.0,
            "KafkaPartitionLagZeroDowntime_consumer_group_rebalance_Probe_086"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_087",
            "offset_commit_eos_staffreview",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "RealTimeAds_KafkaPartitionLag",
            38,
            3,
            1.9,
            93.6,
            "KafkaPartitionLagStaffReview_offset_commit_eos_Probe_087"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_088",
            "compacted_changelog_edgeboundary",
            "O_N_LINEAR_KAFKAPARTITIONLAG",
            "DistributedKV_KafkaPartitionLag",
            70,
            4,
            2.05,
            88.9,
            "KafkaPartitionLagEdgeBoundary_compacted_changelog_Probe_088"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_089",
            "isr_min_ack_faultrecovery",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "CloudInfra_KafkaPartitionLag",
            108,
            5,
            2.2,
            84.2,
            "KafkaPartitionLagFaultRecovery_isr_min_ack_Probe_089"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_090",
            "dlq_backoff_shardrebalance",
            "O_N_SQRT_N_KAFKAPARTITIONLAG",
            "HyperScaleDB_KafkaPartitionLag",
            150,
            1,
            1.0,
            78.3,
            "KafkaPartitionLagShardRebalance_dlq_backoff_Probe_090"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_091",
            "consumer_group_rebalance_lockcontention",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "DevProductivity_KafkaPartitionLag",
            220,
            2,
            1.15,
            79.4,
            "KafkaPartitionLagLockContention_consumer_group_rebalance_Probe_091"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_092",
            "offset_commit_eos_invariantaudit",
            "O_1_CONST_KAFKAPARTITIONLAG",
            "RealTimeAds_KafkaPartitionLag",
            50,
            3,
            1.3,
            96.0,
            "KafkaPartitionLagInvariantAudit_offset_commit_eos_Probe_092"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_093",
            "compacted_changelog_failoverdrill",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "DistributedKV_KafkaPartitionLag",
            68,
            4,
            1.45,
            95.0,
            "KafkaPartitionLagFailoverDrill_compacted_changelog_Probe_093"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_094",
            "isr_min_ack_productiontrace",
            "O_N_LINEAR_KAFKAPARTITIONLAG",
            "CloudInfra_KafkaPartitionLag",
            100,
            5,
            1.6,
            90.3,
            "KafkaPartitionLagProductionTrace_isr_min_ack_Probe_094"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_095",
            "dlq_backoff_baseline",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "HyperScaleDB_KafkaPartitionLag",
            138,
            1,
            1.75,
            85.6,
            "KafkaPartitionLagBaseline_dlq_backoff_Probe_095"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_096",
            "consumer_group_rebalance_streamingload",
            "O_N_SQRT_N_KAFKAPARTITIONLAG",
            "DevProductivity_KafkaPartitionLag",
            180,
            2,
            1.9,
            79.7,
            "KafkaPartitionLagStreamingLoad_consumer_group_rebalance_Probe_096"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_097",
            "offset_commit_eos_scaleout",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "RealTimeAds_KafkaPartitionLag",
            250,
            3,
            2.05,
            71.0,
            "KafkaPartitionLagScaleOut_offset_commit_eos_Probe_097"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_098",
            "compacted_changelog_latencybudget",
            "O_1_CONST_KAFKAPARTITIONLAG",
            "DistributedKV_KafkaPartitionLag",
            80,
            4,
            2.2,
            96.0,
            "KafkaPartitionLagLatencyBudget_compacted_changelog_Probe_098"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_099",
            "isr_min_ack_memoryceiling",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "CloudInfra_KafkaPartitionLag",
            98,
            5,
            1.0,
            96.0,
            "KafkaPartitionLagMemoryCeiling_isr_min_ack_Probe_099"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_100",
            "dlq_backoff_regressioncheck",
            "O_N_LINEAR_KAFKAPARTITIONLAG",
            "HyperScaleDB_KafkaPartitionLag",
            130,
            1,
            1.15,
            91.7,
            "KafkaPartitionLagRegressionCheck_dlq_backoff_Probe_100"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_consumer_group_rebalance_101",
            "consumer_group_rebalance_zerodowntime",
            "O_N_LOG_N_KAFKAPARTITIONLAG",
            "DevProductivity_KafkaPartitionLag",
            168,
            2,
            1.3,
            87.0,
            "KafkaPartitionLagZeroDowntime_consumer_group_rebalance_Probe_101"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_offset_commit_eos_102",
            "offset_commit_eos_staffreview",
            "O_N_SQRT_N_KAFKAPARTITIONLAG",
            "RealTimeAds_KafkaPartitionLag",
            125,
            3,
            1.45,
            81.1,
            "KafkaPartitionLagStaffReview_offset_commit_eos_Probe_102"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_compacted_changelog_103",
            "compacted_changelog_edgeboundary",
            "O_N_2_QUAD_KAFKAPARTITIONLAG",
            "DistributedKV_KafkaPartitionLag",
            195,
            4,
            1.6,
            72.4,
            "KafkaPartitionLagEdgeBoundary_compacted_changelog_Probe_103"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_isr_min_ack_104",
            "isr_min_ack_faultrecovery",
            "O_1_CONST_KAFKAPARTITIONLAG",
            "CloudInfra_KafkaPartitionLag",
            25,
            5,
            1.75,
            91.0,
            "KafkaPartitionLagFaultRecovery_isr_min_ack_Probe_104"
        ));
        batch.add(new KafkaPartitionLagScenarioSpec(
            "kafka_partition_lag_dlq_backoff_105",
            "dlq_backoff_shardrebalance",
            "O_LOG_N_KAFKAPARTITIONLAG",
            "HyperScaleDB_KafkaPartitionLag",
            43,
            1,
            1.9,
            96.0,
            "KafkaPartitionLagShardRebalance_dlq_backoff_Probe_105"
        ));
        return batch;
    }

    public double computeKafkaPartitionLagConsumerGroupRebalanceMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KafkaPartitionLag.consumer_group_rebalance");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeKafkaPartitionLagOffsetCommitEosMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KafkaPartitionLag.offset_commit_eos");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeKafkaPartitionLagCompactedChangelogMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KafkaPartitionLag.compacted_changelog");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeKafkaPartitionLagIsrMinAckMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KafkaPartitionLag.isr_min_ack");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeKafkaPartitionLagDlqBackoffMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for KafkaPartitionLag.dlq_backoff");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
