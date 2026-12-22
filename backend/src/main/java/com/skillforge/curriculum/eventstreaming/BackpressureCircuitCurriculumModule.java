package com.skillforge.curriculum.eventstreaming;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class BackpressureCircuitCurriculumModule {

    public record BackpressureCircuitScenarioSpec(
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

    public record BackpressureCircuitEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<BackpressureCircuitScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, BackpressureCircuitScenarioSpec> registryIndex = new LinkedHashMap<>();

    public BackpressureCircuitCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<BackpressureCircuitScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public BackpressureCircuitEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<BackpressureCircuitScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new BackpressureCircuitEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<BackpressureCircuitScenarioSpec> loadPhaseOneEntries() {
        List<BackpressureCircuitScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_001",
            "half_open_probe_edgeboundary",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "CloudInfra_BackpressureCircuit",
            33,
            2,
            1.15,
            96.0,
            "BackpressureCircuitEdgeBoundary_half_open_probe_Probe_001"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_002",
            "adaptive_concurrency_faultrecovery",
            "O_N_LINEAR_BACKPRESSURECIRCUIT",
            "HyperScaleDB_BackpressureCircuit",
            65,
            3,
            1.3,
            91.7,
            "BackpressureCircuitFaultRecovery_adaptive_concurrency_Probe_002"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_003",
            "little_law_queue_shardrebalance",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "DevProductivity_BackpressureCircuit",
            103,
            4,
            1.45,
            87.0,
            "BackpressureCircuitShardRebalance_little_law_queue_Probe_003"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_004",
            "bulkhead_pool_lockcontention",
            "O_N_SQRT_N_BACKPRESSURECIRCUIT",
            "RealTimeAds_BackpressureCircuit",
            145,
            5,
            1.6,
            81.1,
            "BackpressureCircuitLockContention_bulkhead_pool_Probe_004"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_005",
            "load_shedding_invariantaudit",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "DistributedKV_BackpressureCircuit",
            215,
            1,
            1.75,
            72.4,
            "BackpressureCircuitInvariantAudit_load_shedding_Probe_005"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_006",
            "half_open_probe_failoverdrill",
            "O_1_CONST_BACKPRESSURECIRCUIT",
            "CloudInfra_BackpressureCircuit",
            45,
            2,
            1.9,
            91.0,
            "BackpressureCircuitFailoverDrill_half_open_probe_Probe_006"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_007",
            "adaptive_concurrency_productiontrace",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "HyperScaleDB_BackpressureCircuit",
            63,
            3,
            2.05,
            96.0,
            "BackpressureCircuitProductionTrace_adaptive_concurrency_Probe_007"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_008",
            "little_law_queue_baseline",
            "O_N_LINEAR_BACKPRESSURECIRCUIT",
            "DevProductivity_BackpressureCircuit",
            95,
            4,
            2.2,
            93.1,
            "BackpressureCircuitBaseline_little_law_queue_Probe_008"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_009",
            "bulkhead_pool_streamingload",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "RealTimeAds_BackpressureCircuit",
            133,
            5,
            1.0,
            88.4,
            "BackpressureCircuitStreamingLoad_bulkhead_pool_Probe_009"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_010",
            "load_shedding_scaleout",
            "O_N_SQRT_N_BACKPRESSURECIRCUIT",
            "DistributedKV_BackpressureCircuit",
            175,
            1,
            1.15,
            82.5,
            "BackpressureCircuitScaleOut_load_shedding_Probe_010"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_011",
            "half_open_probe_latencybudget",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "CloudInfra_BackpressureCircuit",
            245,
            2,
            1.3,
            73.8,
            "BackpressureCircuitLatencyBudget_half_open_probe_Probe_011"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_012",
            "adaptive_concurrency_memoryceiling",
            "O_1_CONST_BACKPRESSURECIRCUIT",
            "HyperScaleDB_BackpressureCircuit",
            75,
            3,
            1.45,
            92.4,
            "BackpressureCircuitMemoryCeiling_adaptive_concurrency_Probe_012"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_013",
            "little_law_queue_regressioncheck",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "DevProductivity_BackpressureCircuit",
            93,
            4,
            1.6,
            89.4,
            "BackpressureCircuitRegressionCheck_little_law_queue_Probe_013"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_014",
            "bulkhead_pool_zerodowntime",
            "O_N_LINEAR_BACKPRESSURECIRCUIT",
            "RealTimeAds_BackpressureCircuit",
            125,
            5,
            1.75,
            94.5,
            "BackpressureCircuitZeroDowntime_bulkhead_pool_Probe_014"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_015",
            "load_shedding_staffreview",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "DistributedKV_BackpressureCircuit",
            163,
            1,
            1.9,
            89.8,
            "BackpressureCircuitStaffReview_load_shedding_Probe_015"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_016",
            "half_open_probe_edgeboundary",
            "O_N_SQRT_N_BACKPRESSURECIRCUIT",
            "CloudInfra_BackpressureCircuit",
            205,
            2,
            2.05,
            83.9,
            "BackpressureCircuitEdgeBoundary_half_open_probe_Probe_016"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_017",
            "adaptive_concurrency_faultrecovery",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "HyperScaleDB_BackpressureCircuit",
            190,
            3,
            2.2,
            75.2,
            "BackpressureCircuitFaultRecovery_adaptive_concurrency_Probe_017"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_018",
            "little_law_queue_shardrebalance",
            "O_1_CONST_BACKPRESSURECIRCUIT",
            "DevProductivity_BackpressureCircuit",
            20,
            4,
            1.0,
            93.8,
            "BackpressureCircuitShardRebalance_little_law_queue_Probe_018"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_019",
            "bulkhead_pool_lockcontention",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "RealTimeAds_BackpressureCircuit",
            38,
            5,
            1.15,
            90.8,
            "BackpressureCircuitLockContention_bulkhead_pool_Probe_019"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_020",
            "load_shedding_invariantaudit",
            "O_N_LINEAR_BACKPRESSURECIRCUIT",
            "DistributedKV_BackpressureCircuit",
            70,
            1,
            1.3,
            86.1,
            "BackpressureCircuitInvariantAudit_load_shedding_Probe_020"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_021",
            "half_open_probe_failoverdrill",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "CloudInfra_BackpressureCircuit",
            108,
            2,
            1.45,
            91.2,
            "BackpressureCircuitFailoverDrill_half_open_probe_Probe_021"
        ));
        return batch;
    }

    private static List<BackpressureCircuitScenarioSpec> loadPhaseTwoEntries() {
        List<BackpressureCircuitScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_022",
            "adaptive_concurrency_lockcontention",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "FinTechLedger_BackpressureCircuit",
            215,
            3,
            1.6,
            78.0,
            "BackpressureCircuitLockContention_adaptive_concurrency_Probe_022"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_023",
            "little_law_queue_invariantaudit",
            "O_1_CONST_BACKPRESSURECIRCUIT",
            "EdgeSecurity_BackpressureCircuit",
            45,
            4,
            1.75,
            96.0,
            "BackpressureCircuitInvariantAudit_little_law_queue_Probe_023"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_024",
            "bulkhead_pool_failoverdrill",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "CorePlatform_BackpressureCircuit",
            63,
            5,
            1.9,
            93.6,
            "BackpressureCircuitFailoverDrill_bulkhead_pool_Probe_024"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_025",
            "load_shedding_productiontrace",
            "O_N_LINEAR_BACKPRESSURECIRCUIT",
            "AutonomousML_BackpressureCircuit",
            95,
            1,
            2.05,
            88.9,
            "BackpressureCircuitProductionTrace_load_shedding_Probe_025"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_026",
            "half_open_probe_baseline",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "StreamIngest_BackpressureCircuit",
            133,
            2,
            2.2,
            84.2,
            "BackpressureCircuitBaseline_half_open_probe_Probe_026"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_027",
            "adaptive_concurrency_streamingload",
            "O_N_SQRT_N_BACKPRESSURECIRCUIT",
            "FinTechLedger_BackpressureCircuit",
            175,
            3,
            1.0,
            78.3,
            "BackpressureCircuitStreamingLoad_adaptive_concurrency_Probe_027"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_028",
            "little_law_queue_scaleout",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "EdgeSecurity_BackpressureCircuit",
            245,
            4,
            1.15,
            79.4,
            "BackpressureCircuitScaleOut_little_law_queue_Probe_028"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_029",
            "bulkhead_pool_latencybudget",
            "O_1_CONST_BACKPRESSURECIRCUIT",
            "CorePlatform_BackpressureCircuit",
            75,
            5,
            1.3,
            96.0,
            "BackpressureCircuitLatencyBudget_bulkhead_pool_Probe_029"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_030",
            "load_shedding_memoryceiling",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "AutonomousML_BackpressureCircuit",
            93,
            1,
            1.45,
            95.0,
            "BackpressureCircuitMemoryCeiling_load_shedding_Probe_030"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_031",
            "half_open_probe_regressioncheck",
            "O_N_LINEAR_BACKPRESSURECIRCUIT",
            "StreamIngest_BackpressureCircuit",
            125,
            2,
            1.6,
            90.3,
            "BackpressureCircuitRegressionCheck_half_open_probe_Probe_031"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_032",
            "adaptive_concurrency_zerodowntime",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "FinTechLedger_BackpressureCircuit",
            163,
            3,
            1.75,
            85.6,
            "BackpressureCircuitZeroDowntime_adaptive_concurrency_Probe_032"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_033",
            "little_law_queue_staffreview",
            "O_N_SQRT_N_BACKPRESSURECIRCUIT",
            "EdgeSecurity_BackpressureCircuit",
            205,
            4,
            1.9,
            79.7,
            "BackpressureCircuitStaffReview_little_law_queue_Probe_033"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_034",
            "bulkhead_pool_edgeboundary",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "CorePlatform_BackpressureCircuit",
            190,
            5,
            2.05,
            71.0,
            "BackpressureCircuitEdgeBoundary_bulkhead_pool_Probe_034"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_035",
            "load_shedding_faultrecovery",
            "O_1_CONST_BACKPRESSURECIRCUIT",
            "AutonomousML_BackpressureCircuit",
            20,
            1,
            2.2,
            96.0,
            "BackpressureCircuitFaultRecovery_load_shedding_Probe_035"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_036",
            "half_open_probe_shardrebalance",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "StreamIngest_BackpressureCircuit",
            38,
            2,
            1.0,
            96.0,
            "BackpressureCircuitShardRebalance_half_open_probe_Probe_036"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_037",
            "adaptive_concurrency_lockcontention",
            "O_N_LINEAR_BACKPRESSURECIRCUIT",
            "FinTechLedger_BackpressureCircuit",
            70,
            3,
            1.15,
            91.7,
            "BackpressureCircuitLockContention_adaptive_concurrency_Probe_037"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_038",
            "little_law_queue_invariantaudit",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "EdgeSecurity_BackpressureCircuit",
            108,
            4,
            1.3,
            87.0,
            "BackpressureCircuitInvariantAudit_little_law_queue_Probe_038"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_039",
            "bulkhead_pool_failoverdrill",
            "O_N_SQRT_N_BACKPRESSURECIRCUIT",
            "CorePlatform_BackpressureCircuit",
            150,
            5,
            1.45,
            81.1,
            "BackpressureCircuitFailoverDrill_bulkhead_pool_Probe_039"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_040",
            "load_shedding_productiontrace",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "AutonomousML_BackpressureCircuit",
            220,
            1,
            1.6,
            72.4,
            "BackpressureCircuitProductionTrace_load_shedding_Probe_040"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_041",
            "half_open_probe_baseline",
            "O_1_CONST_BACKPRESSURECIRCUIT",
            "StreamIngest_BackpressureCircuit",
            50,
            2,
            1.75,
            91.0,
            "BackpressureCircuitBaseline_half_open_probe_Probe_041"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_042",
            "adaptive_concurrency_streamingload",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "FinTechLedger_BackpressureCircuit",
            68,
            3,
            1.9,
            96.0,
            "BackpressureCircuitStreamingLoad_adaptive_concurrency_Probe_042"
        ));
        return batch;
    }

    private static List<BackpressureCircuitScenarioSpec> loadPhaseThreeEntries() {
        List<BackpressureCircuitScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_043",
            "little_law_queue_productiontrace",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "RealTimeAds_BackpressureCircuit",
            133,
            4,
            2.05,
            89.8,
            "BackpressureCircuitProductionTrace_little_law_queue_Probe_043"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_044",
            "bulkhead_pool_baseline",
            "O_N_SQRT_N_BACKPRESSURECIRCUIT",
            "DistributedKV_BackpressureCircuit",
            175,
            5,
            2.2,
            83.9,
            "BackpressureCircuitBaseline_bulkhead_pool_Probe_044"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_045",
            "load_shedding_streamingload",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "CloudInfra_BackpressureCircuit",
            245,
            1,
            1.0,
            75.2,
            "BackpressureCircuitStreamingLoad_load_shedding_Probe_045"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_046",
            "half_open_probe_scaleout",
            "O_1_CONST_BACKPRESSURECIRCUIT",
            "HyperScaleDB_BackpressureCircuit",
            75,
            2,
            1.15,
            93.8,
            "BackpressureCircuitScaleOut_half_open_probe_Probe_046"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_047",
            "adaptive_concurrency_latencybudget",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "DevProductivity_BackpressureCircuit",
            93,
            3,
            1.3,
            90.8,
            "BackpressureCircuitLatencyBudget_adaptive_concurrency_Probe_047"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_048",
            "little_law_queue_memoryceiling",
            "O_N_LINEAR_BACKPRESSURECIRCUIT",
            "RealTimeAds_BackpressureCircuit",
            125,
            4,
            1.45,
            86.1,
            "BackpressureCircuitMemoryCeiling_little_law_queue_Probe_048"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_049",
            "bulkhead_pool_regressioncheck",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "DistributedKV_BackpressureCircuit",
            163,
            5,
            1.6,
            91.2,
            "BackpressureCircuitRegressionCheck_bulkhead_pool_Probe_049"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_050",
            "load_shedding_zerodowntime",
            "O_N_SQRT_N_BACKPRESSURECIRCUIT",
            "CloudInfra_BackpressureCircuit",
            205,
            1,
            1.75,
            85.3,
            "BackpressureCircuitZeroDowntime_load_shedding_Probe_050"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_051",
            "half_open_probe_staffreview",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "HyperScaleDB_BackpressureCircuit",
            190,
            2,
            1.9,
            76.6,
            "BackpressureCircuitStaffReview_half_open_probe_Probe_051"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_052",
            "adaptive_concurrency_edgeboundary",
            "O_1_CONST_BACKPRESSURECIRCUIT",
            "DevProductivity_BackpressureCircuit",
            20,
            3,
            2.05,
            95.2,
            "BackpressureCircuitEdgeBoundary_adaptive_concurrency_Probe_052"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_053",
            "little_law_queue_faultrecovery",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "RealTimeAds_BackpressureCircuit",
            38,
            4,
            2.2,
            92.2,
            "BackpressureCircuitFaultRecovery_little_law_queue_Probe_053"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_054",
            "bulkhead_pool_shardrebalance",
            "O_N_LINEAR_BACKPRESSURECIRCUIT",
            "DistributedKV_BackpressureCircuit",
            70,
            5,
            1.0,
            87.5,
            "BackpressureCircuitShardRebalance_bulkhead_pool_Probe_054"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_055",
            "load_shedding_lockcontention",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "CloudInfra_BackpressureCircuit",
            108,
            1,
            1.15,
            82.8,
            "BackpressureCircuitLockContention_load_shedding_Probe_055"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_056",
            "half_open_probe_invariantaudit",
            "O_N_SQRT_N_BACKPRESSURECIRCUIT",
            "HyperScaleDB_BackpressureCircuit",
            150,
            2,
            1.3,
            86.7,
            "BackpressureCircuitInvariantAudit_half_open_probe_Probe_056"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_057",
            "adaptive_concurrency_failoverdrill",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "DevProductivity_BackpressureCircuit",
            220,
            3,
            1.45,
            78.0,
            "BackpressureCircuitFailoverDrill_adaptive_concurrency_Probe_057"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_058",
            "little_law_queue_productiontrace",
            "O_1_CONST_BACKPRESSURECIRCUIT",
            "RealTimeAds_BackpressureCircuit",
            50,
            4,
            1.6,
            96.0,
            "BackpressureCircuitProductionTrace_little_law_queue_Probe_058"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_059",
            "bulkhead_pool_baseline",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "DistributedKV_BackpressureCircuit",
            68,
            5,
            1.75,
            93.6,
            "BackpressureCircuitBaseline_bulkhead_pool_Probe_059"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_060",
            "load_shedding_streamingload",
            "O_N_LINEAR_BACKPRESSURECIRCUIT",
            "CloudInfra_BackpressureCircuit",
            100,
            1,
            1.9,
            88.9,
            "BackpressureCircuitStreamingLoad_load_shedding_Probe_060"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_061",
            "half_open_probe_scaleout",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "HyperScaleDB_BackpressureCircuit",
            138,
            2,
            2.05,
            84.2,
            "BackpressureCircuitScaleOut_half_open_probe_Probe_061"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_062",
            "adaptive_concurrency_latencybudget",
            "O_N_SQRT_N_BACKPRESSURECIRCUIT",
            "DevProductivity_BackpressureCircuit",
            180,
            3,
            2.2,
            78.3,
            "BackpressureCircuitLatencyBudget_adaptive_concurrency_Probe_062"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_063",
            "little_law_queue_memoryceiling",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "RealTimeAds_BackpressureCircuit",
            250,
            4,
            1.0,
            79.4,
            "BackpressureCircuitMemoryCeiling_little_law_queue_Probe_063"
        ));
        return batch;
    }

    private static List<BackpressureCircuitScenarioSpec> loadPhaseFourEntries() {
        List<BackpressureCircuitScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_064",
            "bulkhead_pool_scaleout",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "AutonomousML_BackpressureCircuit",
            93,
            5,
            1.15,
            96.0,
            "BackpressureCircuitScaleOut_bulkhead_pool_Probe_064"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_065",
            "load_shedding_latencybudget",
            "O_N_LINEAR_BACKPRESSURECIRCUIT",
            "StreamIngest_BackpressureCircuit",
            125,
            1,
            1.3,
            91.7,
            "BackpressureCircuitLatencyBudget_load_shedding_Probe_065"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_066",
            "half_open_probe_memoryceiling",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "FinTechLedger_BackpressureCircuit",
            163,
            2,
            1.45,
            87.0,
            "BackpressureCircuitMemoryCeiling_half_open_probe_Probe_066"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_067",
            "adaptive_concurrency_regressioncheck",
            "O_N_SQRT_N_BACKPRESSURECIRCUIT",
            "EdgeSecurity_BackpressureCircuit",
            205,
            3,
            1.6,
            81.1,
            "BackpressureCircuitRegressionCheck_adaptive_concurrency_Probe_067"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_068",
            "little_law_queue_zerodowntime",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "CorePlatform_BackpressureCircuit",
            190,
            4,
            1.75,
            72.4,
            "BackpressureCircuitZeroDowntime_little_law_queue_Probe_068"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_069",
            "bulkhead_pool_staffreview",
            "O_1_CONST_BACKPRESSURECIRCUIT",
            "AutonomousML_BackpressureCircuit",
            20,
            5,
            1.9,
            91.0,
            "BackpressureCircuitStaffReview_bulkhead_pool_Probe_069"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_070",
            "load_shedding_edgeboundary",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "StreamIngest_BackpressureCircuit",
            38,
            1,
            2.05,
            96.0,
            "BackpressureCircuitEdgeBoundary_load_shedding_Probe_070"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_071",
            "half_open_probe_faultrecovery",
            "O_N_LINEAR_BACKPRESSURECIRCUIT",
            "FinTechLedger_BackpressureCircuit",
            70,
            2,
            2.2,
            93.1,
            "BackpressureCircuitFaultRecovery_half_open_probe_Probe_071"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_072",
            "adaptive_concurrency_shardrebalance",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "EdgeSecurity_BackpressureCircuit",
            108,
            3,
            1.0,
            88.4,
            "BackpressureCircuitShardRebalance_adaptive_concurrency_Probe_072"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_073",
            "little_law_queue_lockcontention",
            "O_N_SQRT_N_BACKPRESSURECIRCUIT",
            "CorePlatform_BackpressureCircuit",
            150,
            4,
            1.15,
            82.5,
            "BackpressureCircuitLockContention_little_law_queue_Probe_073"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_074",
            "bulkhead_pool_invariantaudit",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "AutonomousML_BackpressureCircuit",
            220,
            5,
            1.3,
            73.8,
            "BackpressureCircuitInvariantAudit_bulkhead_pool_Probe_074"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_075",
            "load_shedding_failoverdrill",
            "O_1_CONST_BACKPRESSURECIRCUIT",
            "StreamIngest_BackpressureCircuit",
            50,
            1,
            1.45,
            92.4,
            "BackpressureCircuitFailoverDrill_load_shedding_Probe_075"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_076",
            "half_open_probe_productiontrace",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "FinTechLedger_BackpressureCircuit",
            68,
            2,
            1.6,
            89.4,
            "BackpressureCircuitProductionTrace_half_open_probe_Probe_076"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_077",
            "adaptive_concurrency_baseline",
            "O_N_LINEAR_BACKPRESSURECIRCUIT",
            "EdgeSecurity_BackpressureCircuit",
            100,
            3,
            1.75,
            94.5,
            "BackpressureCircuitBaseline_adaptive_concurrency_Probe_077"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_078",
            "little_law_queue_streamingload",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "CorePlatform_BackpressureCircuit",
            138,
            4,
            1.9,
            89.8,
            "BackpressureCircuitStreamingLoad_little_law_queue_Probe_078"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_079",
            "bulkhead_pool_scaleout",
            "O_N_SQRT_N_BACKPRESSURECIRCUIT",
            "AutonomousML_BackpressureCircuit",
            180,
            5,
            2.05,
            83.9,
            "BackpressureCircuitScaleOut_bulkhead_pool_Probe_079"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_080",
            "load_shedding_latencybudget",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "StreamIngest_BackpressureCircuit",
            250,
            1,
            2.2,
            75.2,
            "BackpressureCircuitLatencyBudget_load_shedding_Probe_080"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_081",
            "half_open_probe_memoryceiling",
            "O_1_CONST_BACKPRESSURECIRCUIT",
            "FinTechLedger_BackpressureCircuit",
            80,
            2,
            1.0,
            93.8,
            "BackpressureCircuitMemoryCeiling_half_open_probe_Probe_081"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_082",
            "adaptive_concurrency_regressioncheck",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "EdgeSecurity_BackpressureCircuit",
            98,
            3,
            1.15,
            90.8,
            "BackpressureCircuitRegressionCheck_adaptive_concurrency_Probe_082"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_083",
            "little_law_queue_zerodowntime",
            "O_N_LINEAR_BACKPRESSURECIRCUIT",
            "CorePlatform_BackpressureCircuit",
            130,
            4,
            1.3,
            86.1,
            "BackpressureCircuitZeroDowntime_little_law_queue_Probe_083"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_084",
            "bulkhead_pool_staffreview",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "AutonomousML_BackpressureCircuit",
            168,
            5,
            1.45,
            91.2,
            "BackpressureCircuitStaffReview_bulkhead_pool_Probe_084"
        ));
        return batch;
    }

    private static List<BackpressureCircuitScenarioSpec> loadPhaseFiveEntries() {
        List<BackpressureCircuitScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_085",
            "load_shedding_regressioncheck",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "HyperScaleDB_BackpressureCircuit",
            190,
            1,
            1.6,
            78.0,
            "BackpressureCircuitRegressionCheck_load_shedding_Probe_085"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_086",
            "half_open_probe_zerodowntime",
            "O_1_CONST_BACKPRESSURECIRCUIT",
            "DevProductivity_BackpressureCircuit",
            20,
            2,
            1.75,
            96.0,
            "BackpressureCircuitZeroDowntime_half_open_probe_Probe_086"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_087",
            "adaptive_concurrency_staffreview",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "RealTimeAds_BackpressureCircuit",
            38,
            3,
            1.9,
            93.6,
            "BackpressureCircuitStaffReview_adaptive_concurrency_Probe_087"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_088",
            "little_law_queue_edgeboundary",
            "O_N_LINEAR_BACKPRESSURECIRCUIT",
            "DistributedKV_BackpressureCircuit",
            70,
            4,
            2.05,
            88.9,
            "BackpressureCircuitEdgeBoundary_little_law_queue_Probe_088"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_089",
            "bulkhead_pool_faultrecovery",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "CloudInfra_BackpressureCircuit",
            108,
            5,
            2.2,
            84.2,
            "BackpressureCircuitFaultRecovery_bulkhead_pool_Probe_089"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_090",
            "load_shedding_shardrebalance",
            "O_N_SQRT_N_BACKPRESSURECIRCUIT",
            "HyperScaleDB_BackpressureCircuit",
            150,
            1,
            1.0,
            78.3,
            "BackpressureCircuitShardRebalance_load_shedding_Probe_090"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_091",
            "half_open_probe_lockcontention",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "DevProductivity_BackpressureCircuit",
            220,
            2,
            1.15,
            79.4,
            "BackpressureCircuitLockContention_half_open_probe_Probe_091"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_092",
            "adaptive_concurrency_invariantaudit",
            "O_1_CONST_BACKPRESSURECIRCUIT",
            "RealTimeAds_BackpressureCircuit",
            50,
            3,
            1.3,
            96.0,
            "BackpressureCircuitInvariantAudit_adaptive_concurrency_Probe_092"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_093",
            "little_law_queue_failoverdrill",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "DistributedKV_BackpressureCircuit",
            68,
            4,
            1.45,
            95.0,
            "BackpressureCircuitFailoverDrill_little_law_queue_Probe_093"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_094",
            "bulkhead_pool_productiontrace",
            "O_N_LINEAR_BACKPRESSURECIRCUIT",
            "CloudInfra_BackpressureCircuit",
            100,
            5,
            1.6,
            90.3,
            "BackpressureCircuitProductionTrace_bulkhead_pool_Probe_094"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_095",
            "load_shedding_baseline",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "HyperScaleDB_BackpressureCircuit",
            138,
            1,
            1.75,
            85.6,
            "BackpressureCircuitBaseline_load_shedding_Probe_095"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_096",
            "half_open_probe_streamingload",
            "O_N_SQRT_N_BACKPRESSURECIRCUIT",
            "DevProductivity_BackpressureCircuit",
            180,
            2,
            1.9,
            79.7,
            "BackpressureCircuitStreamingLoad_half_open_probe_Probe_096"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_097",
            "adaptive_concurrency_scaleout",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "RealTimeAds_BackpressureCircuit",
            250,
            3,
            2.05,
            71.0,
            "BackpressureCircuitScaleOut_adaptive_concurrency_Probe_097"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_098",
            "little_law_queue_latencybudget",
            "O_1_CONST_BACKPRESSURECIRCUIT",
            "DistributedKV_BackpressureCircuit",
            80,
            4,
            2.2,
            96.0,
            "BackpressureCircuitLatencyBudget_little_law_queue_Probe_098"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_099",
            "bulkhead_pool_memoryceiling",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "CloudInfra_BackpressureCircuit",
            98,
            5,
            1.0,
            96.0,
            "BackpressureCircuitMemoryCeiling_bulkhead_pool_Probe_099"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_100",
            "load_shedding_regressioncheck",
            "O_N_LINEAR_BACKPRESSURECIRCUIT",
            "HyperScaleDB_BackpressureCircuit",
            130,
            1,
            1.15,
            91.7,
            "BackpressureCircuitRegressionCheck_load_shedding_Probe_100"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_half_open_probe_101",
            "half_open_probe_zerodowntime",
            "O_N_LOG_N_BACKPRESSURECIRCUIT",
            "DevProductivity_BackpressureCircuit",
            168,
            2,
            1.3,
            87.0,
            "BackpressureCircuitZeroDowntime_half_open_probe_Probe_101"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_adaptive_concurrency_102",
            "adaptive_concurrency_staffreview",
            "O_N_SQRT_N_BACKPRESSURECIRCUIT",
            "RealTimeAds_BackpressureCircuit",
            125,
            3,
            1.45,
            81.1,
            "BackpressureCircuitStaffReview_adaptive_concurrency_Probe_102"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_little_law_queue_103",
            "little_law_queue_edgeboundary",
            "O_N_2_QUAD_BACKPRESSURECIRCUIT",
            "DistributedKV_BackpressureCircuit",
            195,
            4,
            1.6,
            72.4,
            "BackpressureCircuitEdgeBoundary_little_law_queue_Probe_103"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_bulkhead_pool_104",
            "bulkhead_pool_faultrecovery",
            "O_1_CONST_BACKPRESSURECIRCUIT",
            "CloudInfra_BackpressureCircuit",
            25,
            5,
            1.75,
            91.0,
            "BackpressureCircuitFaultRecovery_bulkhead_pool_Probe_104"
        ));
        batch.add(new BackpressureCircuitScenarioSpec(
            "backpressure_circuit_load_shedding_105",
            "load_shedding_shardrebalance",
            "O_LOG_N_BACKPRESSURECIRCUIT",
            "HyperScaleDB_BackpressureCircuit",
            43,
            1,
            1.9,
            96.0,
            "BackpressureCircuitShardRebalance_load_shedding_Probe_105"
        ));
        return batch;
    }

    public double computeBackpressureCircuitHalfOpenProbeMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BackpressureCircuit.half_open_probe");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBackpressureCircuitAdaptiveConcurrencyMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BackpressureCircuit.adaptive_concurrency");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBackpressureCircuitLittleLawQueueMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BackpressureCircuit.little_law_queue");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBackpressureCircuitBulkheadPoolMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BackpressureCircuit.bulkhead_pool");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBackpressureCircuitLoadSheddingMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BackpressureCircuit.load_shedding");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
