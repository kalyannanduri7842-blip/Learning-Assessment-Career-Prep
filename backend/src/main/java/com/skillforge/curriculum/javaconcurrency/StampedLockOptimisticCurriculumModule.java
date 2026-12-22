package com.skillforge.curriculum.javaconcurrency;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class StampedLockOptimisticCurriculumModule {

    public record StampedLockOptimisticScenarioSpec(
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

    public record StampedLockOptimisticEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<StampedLockOptimisticScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, StampedLockOptimisticScenarioSpec> registryIndex = new LinkedHashMap<>();

    public StampedLockOptimisticCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<StampedLockOptimisticScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public StampedLockOptimisticEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<StampedLockOptimisticScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new StampedLockOptimisticEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<StampedLockOptimisticScenarioSpec> loadPhaseOneEntries() {
        List<StampedLockOptimisticScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_001",
            "try_optimistic_read_edgeboundary",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "CloudInfra_StampedLockOptimistic",
            33,
            2,
            1.15,
            96.0,
            "StampedLockOptimisticEdgeBoundary_try_optimistic_read_Probe_001"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_002",
            "lock_convert_write_faultrecovery",
            "O_N_LINEAR_STAMPEDLOCKOPTIMISTIC",
            "HyperScaleDB_StampedLockOptimistic",
            65,
            3,
            1.3,
            91.7,
            "StampedLockOptimisticFaultRecovery_lock_convert_write_Probe_002"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_003",
            "fair_queue_starve_shardrebalance",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "DevProductivity_StampedLockOptimistic",
            103,
            4,
            1.45,
            87.0,
            "StampedLockOptimisticShardRebalance_fair_queue_starve_Probe_003"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_004",
            "phaser_barrier_lockcontention",
            "O_N_SQRT_N_STAMPEDLOCKOPTIMISTIC",
            "RealTimeAds_StampedLockOptimistic",
            145,
            5,
            1.6,
            81.1,
            "StampedLockOptimisticLockContention_phaser_barrier_Probe_004"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_005",
            "read_write_ratio_invariantaudit",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "DistributedKV_StampedLockOptimistic",
            215,
            1,
            1.75,
            72.4,
            "StampedLockOptimisticInvariantAudit_read_write_ratio_Probe_005"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_006",
            "try_optimistic_read_failoverdrill",
            "O_1_CONST_STAMPEDLOCKOPTIMISTIC",
            "CloudInfra_StampedLockOptimistic",
            45,
            2,
            1.9,
            91.0,
            "StampedLockOptimisticFailoverDrill_try_optimistic_read_Probe_006"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_007",
            "lock_convert_write_productiontrace",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "HyperScaleDB_StampedLockOptimistic",
            63,
            3,
            2.05,
            96.0,
            "StampedLockOptimisticProductionTrace_lock_convert_write_Probe_007"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_008",
            "fair_queue_starve_baseline",
            "O_N_LINEAR_STAMPEDLOCKOPTIMISTIC",
            "DevProductivity_StampedLockOptimistic",
            95,
            4,
            2.2,
            93.1,
            "StampedLockOptimisticBaseline_fair_queue_starve_Probe_008"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_009",
            "phaser_barrier_streamingload",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "RealTimeAds_StampedLockOptimistic",
            133,
            5,
            1.0,
            88.4,
            "StampedLockOptimisticStreamingLoad_phaser_barrier_Probe_009"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_010",
            "read_write_ratio_scaleout",
            "O_N_SQRT_N_STAMPEDLOCKOPTIMISTIC",
            "DistributedKV_StampedLockOptimistic",
            175,
            1,
            1.15,
            82.5,
            "StampedLockOptimisticScaleOut_read_write_ratio_Probe_010"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_011",
            "try_optimistic_read_latencybudget",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "CloudInfra_StampedLockOptimistic",
            245,
            2,
            1.3,
            73.8,
            "StampedLockOptimisticLatencyBudget_try_optimistic_read_Probe_011"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_012",
            "lock_convert_write_memoryceiling",
            "O_1_CONST_STAMPEDLOCKOPTIMISTIC",
            "HyperScaleDB_StampedLockOptimistic",
            75,
            3,
            1.45,
            92.4,
            "StampedLockOptimisticMemoryCeiling_lock_convert_write_Probe_012"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_013",
            "fair_queue_starve_regressioncheck",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "DevProductivity_StampedLockOptimistic",
            93,
            4,
            1.6,
            89.4,
            "StampedLockOptimisticRegressionCheck_fair_queue_starve_Probe_013"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_014",
            "phaser_barrier_zerodowntime",
            "O_N_LINEAR_STAMPEDLOCKOPTIMISTIC",
            "RealTimeAds_StampedLockOptimistic",
            125,
            5,
            1.75,
            94.5,
            "StampedLockOptimisticZeroDowntime_phaser_barrier_Probe_014"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_015",
            "read_write_ratio_staffreview",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "DistributedKV_StampedLockOptimistic",
            163,
            1,
            1.9,
            89.8,
            "StampedLockOptimisticStaffReview_read_write_ratio_Probe_015"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_016",
            "try_optimistic_read_edgeboundary",
            "O_N_SQRT_N_STAMPEDLOCKOPTIMISTIC",
            "CloudInfra_StampedLockOptimistic",
            205,
            2,
            2.05,
            83.9,
            "StampedLockOptimisticEdgeBoundary_try_optimistic_read_Probe_016"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_017",
            "lock_convert_write_faultrecovery",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "HyperScaleDB_StampedLockOptimistic",
            190,
            3,
            2.2,
            75.2,
            "StampedLockOptimisticFaultRecovery_lock_convert_write_Probe_017"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_018",
            "fair_queue_starve_shardrebalance",
            "O_1_CONST_STAMPEDLOCKOPTIMISTIC",
            "DevProductivity_StampedLockOptimistic",
            20,
            4,
            1.0,
            93.8,
            "StampedLockOptimisticShardRebalance_fair_queue_starve_Probe_018"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_019",
            "phaser_barrier_lockcontention",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "RealTimeAds_StampedLockOptimistic",
            38,
            5,
            1.15,
            90.8,
            "StampedLockOptimisticLockContention_phaser_barrier_Probe_019"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_020",
            "read_write_ratio_invariantaudit",
            "O_N_LINEAR_STAMPEDLOCKOPTIMISTIC",
            "DistributedKV_StampedLockOptimistic",
            70,
            1,
            1.3,
            86.1,
            "StampedLockOptimisticInvariantAudit_read_write_ratio_Probe_020"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_021",
            "try_optimistic_read_failoverdrill",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "CloudInfra_StampedLockOptimistic",
            108,
            2,
            1.45,
            91.2,
            "StampedLockOptimisticFailoverDrill_try_optimistic_read_Probe_021"
        ));
        return batch;
    }

    private static List<StampedLockOptimisticScenarioSpec> loadPhaseTwoEntries() {
        List<StampedLockOptimisticScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_022",
            "lock_convert_write_lockcontention",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "FinTechLedger_StampedLockOptimistic",
            215,
            3,
            1.6,
            78.0,
            "StampedLockOptimisticLockContention_lock_convert_write_Probe_022"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_023",
            "fair_queue_starve_invariantaudit",
            "O_1_CONST_STAMPEDLOCKOPTIMISTIC",
            "EdgeSecurity_StampedLockOptimistic",
            45,
            4,
            1.75,
            96.0,
            "StampedLockOptimisticInvariantAudit_fair_queue_starve_Probe_023"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_024",
            "phaser_barrier_failoverdrill",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "CorePlatform_StampedLockOptimistic",
            63,
            5,
            1.9,
            93.6,
            "StampedLockOptimisticFailoverDrill_phaser_barrier_Probe_024"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_025",
            "read_write_ratio_productiontrace",
            "O_N_LINEAR_STAMPEDLOCKOPTIMISTIC",
            "AutonomousML_StampedLockOptimistic",
            95,
            1,
            2.05,
            88.9,
            "StampedLockOptimisticProductionTrace_read_write_ratio_Probe_025"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_026",
            "try_optimistic_read_baseline",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "StreamIngest_StampedLockOptimistic",
            133,
            2,
            2.2,
            84.2,
            "StampedLockOptimisticBaseline_try_optimistic_read_Probe_026"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_027",
            "lock_convert_write_streamingload",
            "O_N_SQRT_N_STAMPEDLOCKOPTIMISTIC",
            "FinTechLedger_StampedLockOptimistic",
            175,
            3,
            1.0,
            78.3,
            "StampedLockOptimisticStreamingLoad_lock_convert_write_Probe_027"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_028",
            "fair_queue_starve_scaleout",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "EdgeSecurity_StampedLockOptimistic",
            245,
            4,
            1.15,
            79.4,
            "StampedLockOptimisticScaleOut_fair_queue_starve_Probe_028"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_029",
            "phaser_barrier_latencybudget",
            "O_1_CONST_STAMPEDLOCKOPTIMISTIC",
            "CorePlatform_StampedLockOptimistic",
            75,
            5,
            1.3,
            96.0,
            "StampedLockOptimisticLatencyBudget_phaser_barrier_Probe_029"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_030",
            "read_write_ratio_memoryceiling",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "AutonomousML_StampedLockOptimistic",
            93,
            1,
            1.45,
            95.0,
            "StampedLockOptimisticMemoryCeiling_read_write_ratio_Probe_030"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_031",
            "try_optimistic_read_regressioncheck",
            "O_N_LINEAR_STAMPEDLOCKOPTIMISTIC",
            "StreamIngest_StampedLockOptimistic",
            125,
            2,
            1.6,
            90.3,
            "StampedLockOptimisticRegressionCheck_try_optimistic_read_Probe_031"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_032",
            "lock_convert_write_zerodowntime",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "FinTechLedger_StampedLockOptimistic",
            163,
            3,
            1.75,
            85.6,
            "StampedLockOptimisticZeroDowntime_lock_convert_write_Probe_032"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_033",
            "fair_queue_starve_staffreview",
            "O_N_SQRT_N_STAMPEDLOCKOPTIMISTIC",
            "EdgeSecurity_StampedLockOptimistic",
            205,
            4,
            1.9,
            79.7,
            "StampedLockOptimisticStaffReview_fair_queue_starve_Probe_033"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_034",
            "phaser_barrier_edgeboundary",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "CorePlatform_StampedLockOptimistic",
            190,
            5,
            2.05,
            71.0,
            "StampedLockOptimisticEdgeBoundary_phaser_barrier_Probe_034"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_035",
            "read_write_ratio_faultrecovery",
            "O_1_CONST_STAMPEDLOCKOPTIMISTIC",
            "AutonomousML_StampedLockOptimistic",
            20,
            1,
            2.2,
            96.0,
            "StampedLockOptimisticFaultRecovery_read_write_ratio_Probe_035"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_036",
            "try_optimistic_read_shardrebalance",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "StreamIngest_StampedLockOptimistic",
            38,
            2,
            1.0,
            96.0,
            "StampedLockOptimisticShardRebalance_try_optimistic_read_Probe_036"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_037",
            "lock_convert_write_lockcontention",
            "O_N_LINEAR_STAMPEDLOCKOPTIMISTIC",
            "FinTechLedger_StampedLockOptimistic",
            70,
            3,
            1.15,
            91.7,
            "StampedLockOptimisticLockContention_lock_convert_write_Probe_037"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_038",
            "fair_queue_starve_invariantaudit",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "EdgeSecurity_StampedLockOptimistic",
            108,
            4,
            1.3,
            87.0,
            "StampedLockOptimisticInvariantAudit_fair_queue_starve_Probe_038"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_039",
            "phaser_barrier_failoverdrill",
            "O_N_SQRT_N_STAMPEDLOCKOPTIMISTIC",
            "CorePlatform_StampedLockOptimistic",
            150,
            5,
            1.45,
            81.1,
            "StampedLockOptimisticFailoverDrill_phaser_barrier_Probe_039"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_040",
            "read_write_ratio_productiontrace",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "AutonomousML_StampedLockOptimistic",
            220,
            1,
            1.6,
            72.4,
            "StampedLockOptimisticProductionTrace_read_write_ratio_Probe_040"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_041",
            "try_optimistic_read_baseline",
            "O_1_CONST_STAMPEDLOCKOPTIMISTIC",
            "StreamIngest_StampedLockOptimistic",
            50,
            2,
            1.75,
            91.0,
            "StampedLockOptimisticBaseline_try_optimistic_read_Probe_041"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_042",
            "lock_convert_write_streamingload",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "FinTechLedger_StampedLockOptimistic",
            68,
            3,
            1.9,
            96.0,
            "StampedLockOptimisticStreamingLoad_lock_convert_write_Probe_042"
        ));
        return batch;
    }

    private static List<StampedLockOptimisticScenarioSpec> loadPhaseThreeEntries() {
        List<StampedLockOptimisticScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_043",
            "fair_queue_starve_productiontrace",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "RealTimeAds_StampedLockOptimistic",
            133,
            4,
            2.05,
            89.8,
            "StampedLockOptimisticProductionTrace_fair_queue_starve_Probe_043"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_044",
            "phaser_barrier_baseline",
            "O_N_SQRT_N_STAMPEDLOCKOPTIMISTIC",
            "DistributedKV_StampedLockOptimistic",
            175,
            5,
            2.2,
            83.9,
            "StampedLockOptimisticBaseline_phaser_barrier_Probe_044"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_045",
            "read_write_ratio_streamingload",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "CloudInfra_StampedLockOptimistic",
            245,
            1,
            1.0,
            75.2,
            "StampedLockOptimisticStreamingLoad_read_write_ratio_Probe_045"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_046",
            "try_optimistic_read_scaleout",
            "O_1_CONST_STAMPEDLOCKOPTIMISTIC",
            "HyperScaleDB_StampedLockOptimistic",
            75,
            2,
            1.15,
            93.8,
            "StampedLockOptimisticScaleOut_try_optimistic_read_Probe_046"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_047",
            "lock_convert_write_latencybudget",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "DevProductivity_StampedLockOptimistic",
            93,
            3,
            1.3,
            90.8,
            "StampedLockOptimisticLatencyBudget_lock_convert_write_Probe_047"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_048",
            "fair_queue_starve_memoryceiling",
            "O_N_LINEAR_STAMPEDLOCKOPTIMISTIC",
            "RealTimeAds_StampedLockOptimistic",
            125,
            4,
            1.45,
            86.1,
            "StampedLockOptimisticMemoryCeiling_fair_queue_starve_Probe_048"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_049",
            "phaser_barrier_regressioncheck",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "DistributedKV_StampedLockOptimistic",
            163,
            5,
            1.6,
            91.2,
            "StampedLockOptimisticRegressionCheck_phaser_barrier_Probe_049"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_050",
            "read_write_ratio_zerodowntime",
            "O_N_SQRT_N_STAMPEDLOCKOPTIMISTIC",
            "CloudInfra_StampedLockOptimistic",
            205,
            1,
            1.75,
            85.3,
            "StampedLockOptimisticZeroDowntime_read_write_ratio_Probe_050"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_051",
            "try_optimistic_read_staffreview",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "HyperScaleDB_StampedLockOptimistic",
            190,
            2,
            1.9,
            76.6,
            "StampedLockOptimisticStaffReview_try_optimistic_read_Probe_051"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_052",
            "lock_convert_write_edgeboundary",
            "O_1_CONST_STAMPEDLOCKOPTIMISTIC",
            "DevProductivity_StampedLockOptimistic",
            20,
            3,
            2.05,
            95.2,
            "StampedLockOptimisticEdgeBoundary_lock_convert_write_Probe_052"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_053",
            "fair_queue_starve_faultrecovery",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "RealTimeAds_StampedLockOptimistic",
            38,
            4,
            2.2,
            92.2,
            "StampedLockOptimisticFaultRecovery_fair_queue_starve_Probe_053"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_054",
            "phaser_barrier_shardrebalance",
            "O_N_LINEAR_STAMPEDLOCKOPTIMISTIC",
            "DistributedKV_StampedLockOptimistic",
            70,
            5,
            1.0,
            87.5,
            "StampedLockOptimisticShardRebalance_phaser_barrier_Probe_054"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_055",
            "read_write_ratio_lockcontention",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "CloudInfra_StampedLockOptimistic",
            108,
            1,
            1.15,
            82.8,
            "StampedLockOptimisticLockContention_read_write_ratio_Probe_055"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_056",
            "try_optimistic_read_invariantaudit",
            "O_N_SQRT_N_STAMPEDLOCKOPTIMISTIC",
            "HyperScaleDB_StampedLockOptimistic",
            150,
            2,
            1.3,
            86.7,
            "StampedLockOptimisticInvariantAudit_try_optimistic_read_Probe_056"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_057",
            "lock_convert_write_failoverdrill",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "DevProductivity_StampedLockOptimistic",
            220,
            3,
            1.45,
            78.0,
            "StampedLockOptimisticFailoverDrill_lock_convert_write_Probe_057"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_058",
            "fair_queue_starve_productiontrace",
            "O_1_CONST_STAMPEDLOCKOPTIMISTIC",
            "RealTimeAds_StampedLockOptimistic",
            50,
            4,
            1.6,
            96.0,
            "StampedLockOptimisticProductionTrace_fair_queue_starve_Probe_058"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_059",
            "phaser_barrier_baseline",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "DistributedKV_StampedLockOptimistic",
            68,
            5,
            1.75,
            93.6,
            "StampedLockOptimisticBaseline_phaser_barrier_Probe_059"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_060",
            "read_write_ratio_streamingload",
            "O_N_LINEAR_STAMPEDLOCKOPTIMISTIC",
            "CloudInfra_StampedLockOptimistic",
            100,
            1,
            1.9,
            88.9,
            "StampedLockOptimisticStreamingLoad_read_write_ratio_Probe_060"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_061",
            "try_optimistic_read_scaleout",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "HyperScaleDB_StampedLockOptimistic",
            138,
            2,
            2.05,
            84.2,
            "StampedLockOptimisticScaleOut_try_optimistic_read_Probe_061"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_062",
            "lock_convert_write_latencybudget",
            "O_N_SQRT_N_STAMPEDLOCKOPTIMISTIC",
            "DevProductivity_StampedLockOptimistic",
            180,
            3,
            2.2,
            78.3,
            "StampedLockOptimisticLatencyBudget_lock_convert_write_Probe_062"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_063",
            "fair_queue_starve_memoryceiling",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "RealTimeAds_StampedLockOptimistic",
            250,
            4,
            1.0,
            79.4,
            "StampedLockOptimisticMemoryCeiling_fair_queue_starve_Probe_063"
        ));
        return batch;
    }

    private static List<StampedLockOptimisticScenarioSpec> loadPhaseFourEntries() {
        List<StampedLockOptimisticScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_064",
            "phaser_barrier_scaleout",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "AutonomousML_StampedLockOptimistic",
            93,
            5,
            1.15,
            96.0,
            "StampedLockOptimisticScaleOut_phaser_barrier_Probe_064"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_065",
            "read_write_ratio_latencybudget",
            "O_N_LINEAR_STAMPEDLOCKOPTIMISTIC",
            "StreamIngest_StampedLockOptimistic",
            125,
            1,
            1.3,
            91.7,
            "StampedLockOptimisticLatencyBudget_read_write_ratio_Probe_065"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_066",
            "try_optimistic_read_memoryceiling",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "FinTechLedger_StampedLockOptimistic",
            163,
            2,
            1.45,
            87.0,
            "StampedLockOptimisticMemoryCeiling_try_optimistic_read_Probe_066"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_067",
            "lock_convert_write_regressioncheck",
            "O_N_SQRT_N_STAMPEDLOCKOPTIMISTIC",
            "EdgeSecurity_StampedLockOptimistic",
            205,
            3,
            1.6,
            81.1,
            "StampedLockOptimisticRegressionCheck_lock_convert_write_Probe_067"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_068",
            "fair_queue_starve_zerodowntime",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "CorePlatform_StampedLockOptimistic",
            190,
            4,
            1.75,
            72.4,
            "StampedLockOptimisticZeroDowntime_fair_queue_starve_Probe_068"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_069",
            "phaser_barrier_staffreview",
            "O_1_CONST_STAMPEDLOCKOPTIMISTIC",
            "AutonomousML_StampedLockOptimistic",
            20,
            5,
            1.9,
            91.0,
            "StampedLockOptimisticStaffReview_phaser_barrier_Probe_069"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_070",
            "read_write_ratio_edgeboundary",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "StreamIngest_StampedLockOptimistic",
            38,
            1,
            2.05,
            96.0,
            "StampedLockOptimisticEdgeBoundary_read_write_ratio_Probe_070"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_071",
            "try_optimistic_read_faultrecovery",
            "O_N_LINEAR_STAMPEDLOCKOPTIMISTIC",
            "FinTechLedger_StampedLockOptimistic",
            70,
            2,
            2.2,
            93.1,
            "StampedLockOptimisticFaultRecovery_try_optimistic_read_Probe_071"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_072",
            "lock_convert_write_shardrebalance",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "EdgeSecurity_StampedLockOptimistic",
            108,
            3,
            1.0,
            88.4,
            "StampedLockOptimisticShardRebalance_lock_convert_write_Probe_072"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_073",
            "fair_queue_starve_lockcontention",
            "O_N_SQRT_N_STAMPEDLOCKOPTIMISTIC",
            "CorePlatform_StampedLockOptimistic",
            150,
            4,
            1.15,
            82.5,
            "StampedLockOptimisticLockContention_fair_queue_starve_Probe_073"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_074",
            "phaser_barrier_invariantaudit",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "AutonomousML_StampedLockOptimistic",
            220,
            5,
            1.3,
            73.8,
            "StampedLockOptimisticInvariantAudit_phaser_barrier_Probe_074"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_075",
            "read_write_ratio_failoverdrill",
            "O_1_CONST_STAMPEDLOCKOPTIMISTIC",
            "StreamIngest_StampedLockOptimistic",
            50,
            1,
            1.45,
            92.4,
            "StampedLockOptimisticFailoverDrill_read_write_ratio_Probe_075"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_076",
            "try_optimistic_read_productiontrace",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "FinTechLedger_StampedLockOptimistic",
            68,
            2,
            1.6,
            89.4,
            "StampedLockOptimisticProductionTrace_try_optimistic_read_Probe_076"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_077",
            "lock_convert_write_baseline",
            "O_N_LINEAR_STAMPEDLOCKOPTIMISTIC",
            "EdgeSecurity_StampedLockOptimistic",
            100,
            3,
            1.75,
            94.5,
            "StampedLockOptimisticBaseline_lock_convert_write_Probe_077"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_078",
            "fair_queue_starve_streamingload",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "CorePlatform_StampedLockOptimistic",
            138,
            4,
            1.9,
            89.8,
            "StampedLockOptimisticStreamingLoad_fair_queue_starve_Probe_078"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_079",
            "phaser_barrier_scaleout",
            "O_N_SQRT_N_STAMPEDLOCKOPTIMISTIC",
            "AutonomousML_StampedLockOptimistic",
            180,
            5,
            2.05,
            83.9,
            "StampedLockOptimisticScaleOut_phaser_barrier_Probe_079"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_080",
            "read_write_ratio_latencybudget",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "StreamIngest_StampedLockOptimistic",
            250,
            1,
            2.2,
            75.2,
            "StampedLockOptimisticLatencyBudget_read_write_ratio_Probe_080"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_081",
            "try_optimistic_read_memoryceiling",
            "O_1_CONST_STAMPEDLOCKOPTIMISTIC",
            "FinTechLedger_StampedLockOptimistic",
            80,
            2,
            1.0,
            93.8,
            "StampedLockOptimisticMemoryCeiling_try_optimistic_read_Probe_081"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_082",
            "lock_convert_write_regressioncheck",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "EdgeSecurity_StampedLockOptimistic",
            98,
            3,
            1.15,
            90.8,
            "StampedLockOptimisticRegressionCheck_lock_convert_write_Probe_082"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_083",
            "fair_queue_starve_zerodowntime",
            "O_N_LINEAR_STAMPEDLOCKOPTIMISTIC",
            "CorePlatform_StampedLockOptimistic",
            130,
            4,
            1.3,
            86.1,
            "StampedLockOptimisticZeroDowntime_fair_queue_starve_Probe_083"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_084",
            "phaser_barrier_staffreview",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "AutonomousML_StampedLockOptimistic",
            168,
            5,
            1.45,
            91.2,
            "StampedLockOptimisticStaffReview_phaser_barrier_Probe_084"
        ));
        return batch;
    }

    private static List<StampedLockOptimisticScenarioSpec> loadPhaseFiveEntries() {
        List<StampedLockOptimisticScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_085",
            "read_write_ratio_regressioncheck",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "HyperScaleDB_StampedLockOptimistic",
            190,
            1,
            1.6,
            78.0,
            "StampedLockOptimisticRegressionCheck_read_write_ratio_Probe_085"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_086",
            "try_optimistic_read_zerodowntime",
            "O_1_CONST_STAMPEDLOCKOPTIMISTIC",
            "DevProductivity_StampedLockOptimistic",
            20,
            2,
            1.75,
            96.0,
            "StampedLockOptimisticZeroDowntime_try_optimistic_read_Probe_086"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_087",
            "lock_convert_write_staffreview",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "RealTimeAds_StampedLockOptimistic",
            38,
            3,
            1.9,
            93.6,
            "StampedLockOptimisticStaffReview_lock_convert_write_Probe_087"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_088",
            "fair_queue_starve_edgeboundary",
            "O_N_LINEAR_STAMPEDLOCKOPTIMISTIC",
            "DistributedKV_StampedLockOptimistic",
            70,
            4,
            2.05,
            88.9,
            "StampedLockOptimisticEdgeBoundary_fair_queue_starve_Probe_088"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_089",
            "phaser_barrier_faultrecovery",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "CloudInfra_StampedLockOptimistic",
            108,
            5,
            2.2,
            84.2,
            "StampedLockOptimisticFaultRecovery_phaser_barrier_Probe_089"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_090",
            "read_write_ratio_shardrebalance",
            "O_N_SQRT_N_STAMPEDLOCKOPTIMISTIC",
            "HyperScaleDB_StampedLockOptimistic",
            150,
            1,
            1.0,
            78.3,
            "StampedLockOptimisticShardRebalance_read_write_ratio_Probe_090"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_091",
            "try_optimistic_read_lockcontention",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "DevProductivity_StampedLockOptimistic",
            220,
            2,
            1.15,
            79.4,
            "StampedLockOptimisticLockContention_try_optimistic_read_Probe_091"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_092",
            "lock_convert_write_invariantaudit",
            "O_1_CONST_STAMPEDLOCKOPTIMISTIC",
            "RealTimeAds_StampedLockOptimistic",
            50,
            3,
            1.3,
            96.0,
            "StampedLockOptimisticInvariantAudit_lock_convert_write_Probe_092"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_093",
            "fair_queue_starve_failoverdrill",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "DistributedKV_StampedLockOptimistic",
            68,
            4,
            1.45,
            95.0,
            "StampedLockOptimisticFailoverDrill_fair_queue_starve_Probe_093"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_094",
            "phaser_barrier_productiontrace",
            "O_N_LINEAR_STAMPEDLOCKOPTIMISTIC",
            "CloudInfra_StampedLockOptimistic",
            100,
            5,
            1.6,
            90.3,
            "StampedLockOptimisticProductionTrace_phaser_barrier_Probe_094"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_095",
            "read_write_ratio_baseline",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "HyperScaleDB_StampedLockOptimistic",
            138,
            1,
            1.75,
            85.6,
            "StampedLockOptimisticBaseline_read_write_ratio_Probe_095"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_096",
            "try_optimistic_read_streamingload",
            "O_N_SQRT_N_STAMPEDLOCKOPTIMISTIC",
            "DevProductivity_StampedLockOptimistic",
            180,
            2,
            1.9,
            79.7,
            "StampedLockOptimisticStreamingLoad_try_optimistic_read_Probe_096"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_097",
            "lock_convert_write_scaleout",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "RealTimeAds_StampedLockOptimistic",
            250,
            3,
            2.05,
            71.0,
            "StampedLockOptimisticScaleOut_lock_convert_write_Probe_097"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_098",
            "fair_queue_starve_latencybudget",
            "O_1_CONST_STAMPEDLOCKOPTIMISTIC",
            "DistributedKV_StampedLockOptimistic",
            80,
            4,
            2.2,
            96.0,
            "StampedLockOptimisticLatencyBudget_fair_queue_starve_Probe_098"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_099",
            "phaser_barrier_memoryceiling",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "CloudInfra_StampedLockOptimistic",
            98,
            5,
            1.0,
            96.0,
            "StampedLockOptimisticMemoryCeiling_phaser_barrier_Probe_099"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_100",
            "read_write_ratio_regressioncheck",
            "O_N_LINEAR_STAMPEDLOCKOPTIMISTIC",
            "HyperScaleDB_StampedLockOptimistic",
            130,
            1,
            1.15,
            91.7,
            "StampedLockOptimisticRegressionCheck_read_write_ratio_Probe_100"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_try_optimistic_read_101",
            "try_optimistic_read_zerodowntime",
            "O_N_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "DevProductivity_StampedLockOptimistic",
            168,
            2,
            1.3,
            87.0,
            "StampedLockOptimisticZeroDowntime_try_optimistic_read_Probe_101"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_lock_convert_write_102",
            "lock_convert_write_staffreview",
            "O_N_SQRT_N_STAMPEDLOCKOPTIMISTIC",
            "RealTimeAds_StampedLockOptimistic",
            125,
            3,
            1.45,
            81.1,
            "StampedLockOptimisticStaffReview_lock_convert_write_Probe_102"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_fair_queue_starve_103",
            "fair_queue_starve_edgeboundary",
            "O_N_2_QUAD_STAMPEDLOCKOPTIMISTIC",
            "DistributedKV_StampedLockOptimistic",
            195,
            4,
            1.6,
            72.4,
            "StampedLockOptimisticEdgeBoundary_fair_queue_starve_Probe_103"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_phaser_barrier_104",
            "phaser_barrier_faultrecovery",
            "O_1_CONST_STAMPEDLOCKOPTIMISTIC",
            "CloudInfra_StampedLockOptimistic",
            25,
            5,
            1.75,
            91.0,
            "StampedLockOptimisticFaultRecovery_phaser_barrier_Probe_104"
        ));
        batch.add(new StampedLockOptimisticScenarioSpec(
            "stamped_lock_optimistic_read_write_ratio_105",
            "read_write_ratio_shardrebalance",
            "O_LOG_N_STAMPEDLOCKOPTIMISTIC",
            "HyperScaleDB_StampedLockOptimistic",
            43,
            1,
            1.9,
            96.0,
            "StampedLockOptimisticShardRebalance_read_write_ratio_Probe_105"
        ));
        return batch;
    }

    public double computeStampedLockOptimisticTryOptimisticReadMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for StampedLockOptimistic.try_optimistic_read");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeStampedLockOptimisticLockConvertWriteMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for StampedLockOptimistic.lock_convert_write");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeStampedLockOptimisticFairQueueStarveMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for StampedLockOptimistic.fair_queue_starve");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeStampedLockOptimisticPhaserBarrierMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for StampedLockOptimistic.phaser_barrier");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeStampedLockOptimisticReadWriteRatioMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for StampedLockOptimistic.read_write_ratio");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
