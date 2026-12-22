package com.skillforge.curriculum.qualityengineering;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class K6LoadTailLatencyCurriculumModule {

    public record K6LoadTailLatencyScenarioSpec(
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

    public record K6LoadTailLatencyEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<K6LoadTailLatencyScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, K6LoadTailLatencyScenarioSpec> registryIndex = new LinkedHashMap<>();

    public K6LoadTailLatencyCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<K6LoadTailLatencyScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public K6LoadTailLatencyEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<K6LoadTailLatencyScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new K6LoadTailLatencyEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<K6LoadTailLatencyScenarioSpec> loadPhaseOneEntries() {
        List<K6LoadTailLatencyScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_001",
            "coordinated_omission_edgeboundary",
            "O_LOG_N_K6LOADTAILLATENCY",
            "CloudInfra_K6LoadTailLatency",
            33,
            2,
            1.15,
            96.0,
            "K6LoadTailLatencyEdgeBoundary_coordinated_omission_Probe_001"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_002",
            "p99_knee_saturation_faultrecovery",
            "O_N_LINEAR_K6LOADTAILLATENCY",
            "HyperScaleDB_K6LoadTailLatency",
            65,
            3,
            1.3,
            91.7,
            "K6LoadTailLatencyFaultRecovery_p99_knee_saturation_Probe_002"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_003",
            "spike_ramp_soak_shardrebalance",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "DevProductivity_K6LoadTailLatency",
            103,
            4,
            1.45,
            87.0,
            "K6LoadTailLatencyShardRebalance_spike_ramp_soak_Probe_003"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_004",
            "vu_arrival_open_lockcontention",
            "O_N_SQRT_N_K6LOADTAILLATENCY",
            "RealTimeAds_K6LoadTailLatency",
            145,
            5,
            1.6,
            81.1,
            "K6LoadTailLatencyLockContention_vu_arrival_open_Probe_004"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_005",
            "db_pool_queue_invariantaudit",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "DistributedKV_K6LoadTailLatency",
            215,
            1,
            1.75,
            72.4,
            "K6LoadTailLatencyInvariantAudit_db_pool_queue_Probe_005"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_006",
            "coordinated_omission_failoverdrill",
            "O_1_CONST_K6LOADTAILLATENCY",
            "CloudInfra_K6LoadTailLatency",
            45,
            2,
            1.9,
            91.0,
            "K6LoadTailLatencyFailoverDrill_coordinated_omission_Probe_006"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_007",
            "p99_knee_saturation_productiontrace",
            "O_LOG_N_K6LOADTAILLATENCY",
            "HyperScaleDB_K6LoadTailLatency",
            63,
            3,
            2.05,
            96.0,
            "K6LoadTailLatencyProductionTrace_p99_knee_saturation_Probe_007"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_008",
            "spike_ramp_soak_baseline",
            "O_N_LINEAR_K6LOADTAILLATENCY",
            "DevProductivity_K6LoadTailLatency",
            95,
            4,
            2.2,
            93.1,
            "K6LoadTailLatencyBaseline_spike_ramp_soak_Probe_008"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_009",
            "vu_arrival_open_streamingload",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "RealTimeAds_K6LoadTailLatency",
            133,
            5,
            1.0,
            88.4,
            "K6LoadTailLatencyStreamingLoad_vu_arrival_open_Probe_009"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_010",
            "db_pool_queue_scaleout",
            "O_N_SQRT_N_K6LOADTAILLATENCY",
            "DistributedKV_K6LoadTailLatency",
            175,
            1,
            1.15,
            82.5,
            "K6LoadTailLatencyScaleOut_db_pool_queue_Probe_010"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_011",
            "coordinated_omission_latencybudget",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "CloudInfra_K6LoadTailLatency",
            245,
            2,
            1.3,
            73.8,
            "K6LoadTailLatencyLatencyBudget_coordinated_omission_Probe_011"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_012",
            "p99_knee_saturation_memoryceiling",
            "O_1_CONST_K6LOADTAILLATENCY",
            "HyperScaleDB_K6LoadTailLatency",
            75,
            3,
            1.45,
            92.4,
            "K6LoadTailLatencyMemoryCeiling_p99_knee_saturation_Probe_012"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_013",
            "spike_ramp_soak_regressioncheck",
            "O_LOG_N_K6LOADTAILLATENCY",
            "DevProductivity_K6LoadTailLatency",
            93,
            4,
            1.6,
            89.4,
            "K6LoadTailLatencyRegressionCheck_spike_ramp_soak_Probe_013"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_014",
            "vu_arrival_open_zerodowntime",
            "O_N_LINEAR_K6LOADTAILLATENCY",
            "RealTimeAds_K6LoadTailLatency",
            125,
            5,
            1.75,
            94.5,
            "K6LoadTailLatencyZeroDowntime_vu_arrival_open_Probe_014"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_015",
            "db_pool_queue_staffreview",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "DistributedKV_K6LoadTailLatency",
            163,
            1,
            1.9,
            89.8,
            "K6LoadTailLatencyStaffReview_db_pool_queue_Probe_015"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_016",
            "coordinated_omission_edgeboundary",
            "O_N_SQRT_N_K6LOADTAILLATENCY",
            "CloudInfra_K6LoadTailLatency",
            205,
            2,
            2.05,
            83.9,
            "K6LoadTailLatencyEdgeBoundary_coordinated_omission_Probe_016"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_017",
            "p99_knee_saturation_faultrecovery",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "HyperScaleDB_K6LoadTailLatency",
            190,
            3,
            2.2,
            75.2,
            "K6LoadTailLatencyFaultRecovery_p99_knee_saturation_Probe_017"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_018",
            "spike_ramp_soak_shardrebalance",
            "O_1_CONST_K6LOADTAILLATENCY",
            "DevProductivity_K6LoadTailLatency",
            20,
            4,
            1.0,
            93.8,
            "K6LoadTailLatencyShardRebalance_spike_ramp_soak_Probe_018"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_019",
            "vu_arrival_open_lockcontention",
            "O_LOG_N_K6LOADTAILLATENCY",
            "RealTimeAds_K6LoadTailLatency",
            38,
            5,
            1.15,
            90.8,
            "K6LoadTailLatencyLockContention_vu_arrival_open_Probe_019"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_020",
            "db_pool_queue_invariantaudit",
            "O_N_LINEAR_K6LOADTAILLATENCY",
            "DistributedKV_K6LoadTailLatency",
            70,
            1,
            1.3,
            86.1,
            "K6LoadTailLatencyInvariantAudit_db_pool_queue_Probe_020"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_021",
            "coordinated_omission_failoverdrill",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "CloudInfra_K6LoadTailLatency",
            108,
            2,
            1.45,
            91.2,
            "K6LoadTailLatencyFailoverDrill_coordinated_omission_Probe_021"
        ));
        return batch;
    }

    private static List<K6LoadTailLatencyScenarioSpec> loadPhaseTwoEntries() {
        List<K6LoadTailLatencyScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_022",
            "p99_knee_saturation_lockcontention",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "FinTechLedger_K6LoadTailLatency",
            215,
            3,
            1.6,
            78.0,
            "K6LoadTailLatencyLockContention_p99_knee_saturation_Probe_022"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_023",
            "spike_ramp_soak_invariantaudit",
            "O_1_CONST_K6LOADTAILLATENCY",
            "EdgeSecurity_K6LoadTailLatency",
            45,
            4,
            1.75,
            96.0,
            "K6LoadTailLatencyInvariantAudit_spike_ramp_soak_Probe_023"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_024",
            "vu_arrival_open_failoverdrill",
            "O_LOG_N_K6LOADTAILLATENCY",
            "CorePlatform_K6LoadTailLatency",
            63,
            5,
            1.9,
            93.6,
            "K6LoadTailLatencyFailoverDrill_vu_arrival_open_Probe_024"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_025",
            "db_pool_queue_productiontrace",
            "O_N_LINEAR_K6LOADTAILLATENCY",
            "AutonomousML_K6LoadTailLatency",
            95,
            1,
            2.05,
            88.9,
            "K6LoadTailLatencyProductionTrace_db_pool_queue_Probe_025"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_026",
            "coordinated_omission_baseline",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "StreamIngest_K6LoadTailLatency",
            133,
            2,
            2.2,
            84.2,
            "K6LoadTailLatencyBaseline_coordinated_omission_Probe_026"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_027",
            "p99_knee_saturation_streamingload",
            "O_N_SQRT_N_K6LOADTAILLATENCY",
            "FinTechLedger_K6LoadTailLatency",
            175,
            3,
            1.0,
            78.3,
            "K6LoadTailLatencyStreamingLoad_p99_knee_saturation_Probe_027"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_028",
            "spike_ramp_soak_scaleout",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "EdgeSecurity_K6LoadTailLatency",
            245,
            4,
            1.15,
            79.4,
            "K6LoadTailLatencyScaleOut_spike_ramp_soak_Probe_028"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_029",
            "vu_arrival_open_latencybudget",
            "O_1_CONST_K6LOADTAILLATENCY",
            "CorePlatform_K6LoadTailLatency",
            75,
            5,
            1.3,
            96.0,
            "K6LoadTailLatencyLatencyBudget_vu_arrival_open_Probe_029"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_030",
            "db_pool_queue_memoryceiling",
            "O_LOG_N_K6LOADTAILLATENCY",
            "AutonomousML_K6LoadTailLatency",
            93,
            1,
            1.45,
            95.0,
            "K6LoadTailLatencyMemoryCeiling_db_pool_queue_Probe_030"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_031",
            "coordinated_omission_regressioncheck",
            "O_N_LINEAR_K6LOADTAILLATENCY",
            "StreamIngest_K6LoadTailLatency",
            125,
            2,
            1.6,
            90.3,
            "K6LoadTailLatencyRegressionCheck_coordinated_omission_Probe_031"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_032",
            "p99_knee_saturation_zerodowntime",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "FinTechLedger_K6LoadTailLatency",
            163,
            3,
            1.75,
            85.6,
            "K6LoadTailLatencyZeroDowntime_p99_knee_saturation_Probe_032"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_033",
            "spike_ramp_soak_staffreview",
            "O_N_SQRT_N_K6LOADTAILLATENCY",
            "EdgeSecurity_K6LoadTailLatency",
            205,
            4,
            1.9,
            79.7,
            "K6LoadTailLatencyStaffReview_spike_ramp_soak_Probe_033"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_034",
            "vu_arrival_open_edgeboundary",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "CorePlatform_K6LoadTailLatency",
            190,
            5,
            2.05,
            71.0,
            "K6LoadTailLatencyEdgeBoundary_vu_arrival_open_Probe_034"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_035",
            "db_pool_queue_faultrecovery",
            "O_1_CONST_K6LOADTAILLATENCY",
            "AutonomousML_K6LoadTailLatency",
            20,
            1,
            2.2,
            96.0,
            "K6LoadTailLatencyFaultRecovery_db_pool_queue_Probe_035"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_036",
            "coordinated_omission_shardrebalance",
            "O_LOG_N_K6LOADTAILLATENCY",
            "StreamIngest_K6LoadTailLatency",
            38,
            2,
            1.0,
            96.0,
            "K6LoadTailLatencyShardRebalance_coordinated_omission_Probe_036"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_037",
            "p99_knee_saturation_lockcontention",
            "O_N_LINEAR_K6LOADTAILLATENCY",
            "FinTechLedger_K6LoadTailLatency",
            70,
            3,
            1.15,
            91.7,
            "K6LoadTailLatencyLockContention_p99_knee_saturation_Probe_037"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_038",
            "spike_ramp_soak_invariantaudit",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "EdgeSecurity_K6LoadTailLatency",
            108,
            4,
            1.3,
            87.0,
            "K6LoadTailLatencyInvariantAudit_spike_ramp_soak_Probe_038"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_039",
            "vu_arrival_open_failoverdrill",
            "O_N_SQRT_N_K6LOADTAILLATENCY",
            "CorePlatform_K6LoadTailLatency",
            150,
            5,
            1.45,
            81.1,
            "K6LoadTailLatencyFailoverDrill_vu_arrival_open_Probe_039"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_040",
            "db_pool_queue_productiontrace",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "AutonomousML_K6LoadTailLatency",
            220,
            1,
            1.6,
            72.4,
            "K6LoadTailLatencyProductionTrace_db_pool_queue_Probe_040"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_041",
            "coordinated_omission_baseline",
            "O_1_CONST_K6LOADTAILLATENCY",
            "StreamIngest_K6LoadTailLatency",
            50,
            2,
            1.75,
            91.0,
            "K6LoadTailLatencyBaseline_coordinated_omission_Probe_041"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_042",
            "p99_knee_saturation_streamingload",
            "O_LOG_N_K6LOADTAILLATENCY",
            "FinTechLedger_K6LoadTailLatency",
            68,
            3,
            1.9,
            96.0,
            "K6LoadTailLatencyStreamingLoad_p99_knee_saturation_Probe_042"
        ));
        return batch;
    }

    private static List<K6LoadTailLatencyScenarioSpec> loadPhaseThreeEntries() {
        List<K6LoadTailLatencyScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_043",
            "spike_ramp_soak_productiontrace",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "RealTimeAds_K6LoadTailLatency",
            133,
            4,
            2.05,
            89.8,
            "K6LoadTailLatencyProductionTrace_spike_ramp_soak_Probe_043"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_044",
            "vu_arrival_open_baseline",
            "O_N_SQRT_N_K6LOADTAILLATENCY",
            "DistributedKV_K6LoadTailLatency",
            175,
            5,
            2.2,
            83.9,
            "K6LoadTailLatencyBaseline_vu_arrival_open_Probe_044"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_045",
            "db_pool_queue_streamingload",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "CloudInfra_K6LoadTailLatency",
            245,
            1,
            1.0,
            75.2,
            "K6LoadTailLatencyStreamingLoad_db_pool_queue_Probe_045"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_046",
            "coordinated_omission_scaleout",
            "O_1_CONST_K6LOADTAILLATENCY",
            "HyperScaleDB_K6LoadTailLatency",
            75,
            2,
            1.15,
            93.8,
            "K6LoadTailLatencyScaleOut_coordinated_omission_Probe_046"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_047",
            "p99_knee_saturation_latencybudget",
            "O_LOG_N_K6LOADTAILLATENCY",
            "DevProductivity_K6LoadTailLatency",
            93,
            3,
            1.3,
            90.8,
            "K6LoadTailLatencyLatencyBudget_p99_knee_saturation_Probe_047"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_048",
            "spike_ramp_soak_memoryceiling",
            "O_N_LINEAR_K6LOADTAILLATENCY",
            "RealTimeAds_K6LoadTailLatency",
            125,
            4,
            1.45,
            86.1,
            "K6LoadTailLatencyMemoryCeiling_spike_ramp_soak_Probe_048"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_049",
            "vu_arrival_open_regressioncheck",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "DistributedKV_K6LoadTailLatency",
            163,
            5,
            1.6,
            91.2,
            "K6LoadTailLatencyRegressionCheck_vu_arrival_open_Probe_049"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_050",
            "db_pool_queue_zerodowntime",
            "O_N_SQRT_N_K6LOADTAILLATENCY",
            "CloudInfra_K6LoadTailLatency",
            205,
            1,
            1.75,
            85.3,
            "K6LoadTailLatencyZeroDowntime_db_pool_queue_Probe_050"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_051",
            "coordinated_omission_staffreview",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "HyperScaleDB_K6LoadTailLatency",
            190,
            2,
            1.9,
            76.6,
            "K6LoadTailLatencyStaffReview_coordinated_omission_Probe_051"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_052",
            "p99_knee_saturation_edgeboundary",
            "O_1_CONST_K6LOADTAILLATENCY",
            "DevProductivity_K6LoadTailLatency",
            20,
            3,
            2.05,
            95.2,
            "K6LoadTailLatencyEdgeBoundary_p99_knee_saturation_Probe_052"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_053",
            "spike_ramp_soak_faultrecovery",
            "O_LOG_N_K6LOADTAILLATENCY",
            "RealTimeAds_K6LoadTailLatency",
            38,
            4,
            2.2,
            92.2,
            "K6LoadTailLatencyFaultRecovery_spike_ramp_soak_Probe_053"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_054",
            "vu_arrival_open_shardrebalance",
            "O_N_LINEAR_K6LOADTAILLATENCY",
            "DistributedKV_K6LoadTailLatency",
            70,
            5,
            1.0,
            87.5,
            "K6LoadTailLatencyShardRebalance_vu_arrival_open_Probe_054"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_055",
            "db_pool_queue_lockcontention",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "CloudInfra_K6LoadTailLatency",
            108,
            1,
            1.15,
            82.8,
            "K6LoadTailLatencyLockContention_db_pool_queue_Probe_055"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_056",
            "coordinated_omission_invariantaudit",
            "O_N_SQRT_N_K6LOADTAILLATENCY",
            "HyperScaleDB_K6LoadTailLatency",
            150,
            2,
            1.3,
            86.7,
            "K6LoadTailLatencyInvariantAudit_coordinated_omission_Probe_056"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_057",
            "p99_knee_saturation_failoverdrill",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "DevProductivity_K6LoadTailLatency",
            220,
            3,
            1.45,
            78.0,
            "K6LoadTailLatencyFailoverDrill_p99_knee_saturation_Probe_057"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_058",
            "spike_ramp_soak_productiontrace",
            "O_1_CONST_K6LOADTAILLATENCY",
            "RealTimeAds_K6LoadTailLatency",
            50,
            4,
            1.6,
            96.0,
            "K6LoadTailLatencyProductionTrace_spike_ramp_soak_Probe_058"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_059",
            "vu_arrival_open_baseline",
            "O_LOG_N_K6LOADTAILLATENCY",
            "DistributedKV_K6LoadTailLatency",
            68,
            5,
            1.75,
            93.6,
            "K6LoadTailLatencyBaseline_vu_arrival_open_Probe_059"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_060",
            "db_pool_queue_streamingload",
            "O_N_LINEAR_K6LOADTAILLATENCY",
            "CloudInfra_K6LoadTailLatency",
            100,
            1,
            1.9,
            88.9,
            "K6LoadTailLatencyStreamingLoad_db_pool_queue_Probe_060"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_061",
            "coordinated_omission_scaleout",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "HyperScaleDB_K6LoadTailLatency",
            138,
            2,
            2.05,
            84.2,
            "K6LoadTailLatencyScaleOut_coordinated_omission_Probe_061"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_062",
            "p99_knee_saturation_latencybudget",
            "O_N_SQRT_N_K6LOADTAILLATENCY",
            "DevProductivity_K6LoadTailLatency",
            180,
            3,
            2.2,
            78.3,
            "K6LoadTailLatencyLatencyBudget_p99_knee_saturation_Probe_062"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_063",
            "spike_ramp_soak_memoryceiling",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "RealTimeAds_K6LoadTailLatency",
            250,
            4,
            1.0,
            79.4,
            "K6LoadTailLatencyMemoryCeiling_spike_ramp_soak_Probe_063"
        ));
        return batch;
    }

    private static List<K6LoadTailLatencyScenarioSpec> loadPhaseFourEntries() {
        List<K6LoadTailLatencyScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_064",
            "vu_arrival_open_scaleout",
            "O_LOG_N_K6LOADTAILLATENCY",
            "AutonomousML_K6LoadTailLatency",
            93,
            5,
            1.15,
            96.0,
            "K6LoadTailLatencyScaleOut_vu_arrival_open_Probe_064"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_065",
            "db_pool_queue_latencybudget",
            "O_N_LINEAR_K6LOADTAILLATENCY",
            "StreamIngest_K6LoadTailLatency",
            125,
            1,
            1.3,
            91.7,
            "K6LoadTailLatencyLatencyBudget_db_pool_queue_Probe_065"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_066",
            "coordinated_omission_memoryceiling",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "FinTechLedger_K6LoadTailLatency",
            163,
            2,
            1.45,
            87.0,
            "K6LoadTailLatencyMemoryCeiling_coordinated_omission_Probe_066"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_067",
            "p99_knee_saturation_regressioncheck",
            "O_N_SQRT_N_K6LOADTAILLATENCY",
            "EdgeSecurity_K6LoadTailLatency",
            205,
            3,
            1.6,
            81.1,
            "K6LoadTailLatencyRegressionCheck_p99_knee_saturation_Probe_067"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_068",
            "spike_ramp_soak_zerodowntime",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "CorePlatform_K6LoadTailLatency",
            190,
            4,
            1.75,
            72.4,
            "K6LoadTailLatencyZeroDowntime_spike_ramp_soak_Probe_068"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_069",
            "vu_arrival_open_staffreview",
            "O_1_CONST_K6LOADTAILLATENCY",
            "AutonomousML_K6LoadTailLatency",
            20,
            5,
            1.9,
            91.0,
            "K6LoadTailLatencyStaffReview_vu_arrival_open_Probe_069"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_070",
            "db_pool_queue_edgeboundary",
            "O_LOG_N_K6LOADTAILLATENCY",
            "StreamIngest_K6LoadTailLatency",
            38,
            1,
            2.05,
            96.0,
            "K6LoadTailLatencyEdgeBoundary_db_pool_queue_Probe_070"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_071",
            "coordinated_omission_faultrecovery",
            "O_N_LINEAR_K6LOADTAILLATENCY",
            "FinTechLedger_K6LoadTailLatency",
            70,
            2,
            2.2,
            93.1,
            "K6LoadTailLatencyFaultRecovery_coordinated_omission_Probe_071"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_072",
            "p99_knee_saturation_shardrebalance",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "EdgeSecurity_K6LoadTailLatency",
            108,
            3,
            1.0,
            88.4,
            "K6LoadTailLatencyShardRebalance_p99_knee_saturation_Probe_072"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_073",
            "spike_ramp_soak_lockcontention",
            "O_N_SQRT_N_K6LOADTAILLATENCY",
            "CorePlatform_K6LoadTailLatency",
            150,
            4,
            1.15,
            82.5,
            "K6LoadTailLatencyLockContention_spike_ramp_soak_Probe_073"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_074",
            "vu_arrival_open_invariantaudit",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "AutonomousML_K6LoadTailLatency",
            220,
            5,
            1.3,
            73.8,
            "K6LoadTailLatencyInvariantAudit_vu_arrival_open_Probe_074"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_075",
            "db_pool_queue_failoverdrill",
            "O_1_CONST_K6LOADTAILLATENCY",
            "StreamIngest_K6LoadTailLatency",
            50,
            1,
            1.45,
            92.4,
            "K6LoadTailLatencyFailoverDrill_db_pool_queue_Probe_075"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_076",
            "coordinated_omission_productiontrace",
            "O_LOG_N_K6LOADTAILLATENCY",
            "FinTechLedger_K6LoadTailLatency",
            68,
            2,
            1.6,
            89.4,
            "K6LoadTailLatencyProductionTrace_coordinated_omission_Probe_076"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_077",
            "p99_knee_saturation_baseline",
            "O_N_LINEAR_K6LOADTAILLATENCY",
            "EdgeSecurity_K6LoadTailLatency",
            100,
            3,
            1.75,
            94.5,
            "K6LoadTailLatencyBaseline_p99_knee_saturation_Probe_077"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_078",
            "spike_ramp_soak_streamingload",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "CorePlatform_K6LoadTailLatency",
            138,
            4,
            1.9,
            89.8,
            "K6LoadTailLatencyStreamingLoad_spike_ramp_soak_Probe_078"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_079",
            "vu_arrival_open_scaleout",
            "O_N_SQRT_N_K6LOADTAILLATENCY",
            "AutonomousML_K6LoadTailLatency",
            180,
            5,
            2.05,
            83.9,
            "K6LoadTailLatencyScaleOut_vu_arrival_open_Probe_079"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_080",
            "db_pool_queue_latencybudget",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "StreamIngest_K6LoadTailLatency",
            250,
            1,
            2.2,
            75.2,
            "K6LoadTailLatencyLatencyBudget_db_pool_queue_Probe_080"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_081",
            "coordinated_omission_memoryceiling",
            "O_1_CONST_K6LOADTAILLATENCY",
            "FinTechLedger_K6LoadTailLatency",
            80,
            2,
            1.0,
            93.8,
            "K6LoadTailLatencyMemoryCeiling_coordinated_omission_Probe_081"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_082",
            "p99_knee_saturation_regressioncheck",
            "O_LOG_N_K6LOADTAILLATENCY",
            "EdgeSecurity_K6LoadTailLatency",
            98,
            3,
            1.15,
            90.8,
            "K6LoadTailLatencyRegressionCheck_p99_knee_saturation_Probe_082"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_083",
            "spike_ramp_soak_zerodowntime",
            "O_N_LINEAR_K6LOADTAILLATENCY",
            "CorePlatform_K6LoadTailLatency",
            130,
            4,
            1.3,
            86.1,
            "K6LoadTailLatencyZeroDowntime_spike_ramp_soak_Probe_083"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_084",
            "vu_arrival_open_staffreview",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "AutonomousML_K6LoadTailLatency",
            168,
            5,
            1.45,
            91.2,
            "K6LoadTailLatencyStaffReview_vu_arrival_open_Probe_084"
        ));
        return batch;
    }

    private static List<K6LoadTailLatencyScenarioSpec> loadPhaseFiveEntries() {
        List<K6LoadTailLatencyScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_085",
            "db_pool_queue_regressioncheck",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "HyperScaleDB_K6LoadTailLatency",
            190,
            1,
            1.6,
            78.0,
            "K6LoadTailLatencyRegressionCheck_db_pool_queue_Probe_085"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_086",
            "coordinated_omission_zerodowntime",
            "O_1_CONST_K6LOADTAILLATENCY",
            "DevProductivity_K6LoadTailLatency",
            20,
            2,
            1.75,
            96.0,
            "K6LoadTailLatencyZeroDowntime_coordinated_omission_Probe_086"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_087",
            "p99_knee_saturation_staffreview",
            "O_LOG_N_K6LOADTAILLATENCY",
            "RealTimeAds_K6LoadTailLatency",
            38,
            3,
            1.9,
            93.6,
            "K6LoadTailLatencyStaffReview_p99_knee_saturation_Probe_087"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_088",
            "spike_ramp_soak_edgeboundary",
            "O_N_LINEAR_K6LOADTAILLATENCY",
            "DistributedKV_K6LoadTailLatency",
            70,
            4,
            2.05,
            88.9,
            "K6LoadTailLatencyEdgeBoundary_spike_ramp_soak_Probe_088"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_089",
            "vu_arrival_open_faultrecovery",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "CloudInfra_K6LoadTailLatency",
            108,
            5,
            2.2,
            84.2,
            "K6LoadTailLatencyFaultRecovery_vu_arrival_open_Probe_089"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_090",
            "db_pool_queue_shardrebalance",
            "O_N_SQRT_N_K6LOADTAILLATENCY",
            "HyperScaleDB_K6LoadTailLatency",
            150,
            1,
            1.0,
            78.3,
            "K6LoadTailLatencyShardRebalance_db_pool_queue_Probe_090"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_091",
            "coordinated_omission_lockcontention",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "DevProductivity_K6LoadTailLatency",
            220,
            2,
            1.15,
            79.4,
            "K6LoadTailLatencyLockContention_coordinated_omission_Probe_091"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_092",
            "p99_knee_saturation_invariantaudit",
            "O_1_CONST_K6LOADTAILLATENCY",
            "RealTimeAds_K6LoadTailLatency",
            50,
            3,
            1.3,
            96.0,
            "K6LoadTailLatencyInvariantAudit_p99_knee_saturation_Probe_092"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_093",
            "spike_ramp_soak_failoverdrill",
            "O_LOG_N_K6LOADTAILLATENCY",
            "DistributedKV_K6LoadTailLatency",
            68,
            4,
            1.45,
            95.0,
            "K6LoadTailLatencyFailoverDrill_spike_ramp_soak_Probe_093"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_094",
            "vu_arrival_open_productiontrace",
            "O_N_LINEAR_K6LOADTAILLATENCY",
            "CloudInfra_K6LoadTailLatency",
            100,
            5,
            1.6,
            90.3,
            "K6LoadTailLatencyProductionTrace_vu_arrival_open_Probe_094"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_095",
            "db_pool_queue_baseline",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "HyperScaleDB_K6LoadTailLatency",
            138,
            1,
            1.75,
            85.6,
            "K6LoadTailLatencyBaseline_db_pool_queue_Probe_095"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_096",
            "coordinated_omission_streamingload",
            "O_N_SQRT_N_K6LOADTAILLATENCY",
            "DevProductivity_K6LoadTailLatency",
            180,
            2,
            1.9,
            79.7,
            "K6LoadTailLatencyStreamingLoad_coordinated_omission_Probe_096"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_097",
            "p99_knee_saturation_scaleout",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "RealTimeAds_K6LoadTailLatency",
            250,
            3,
            2.05,
            71.0,
            "K6LoadTailLatencyScaleOut_p99_knee_saturation_Probe_097"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_098",
            "spike_ramp_soak_latencybudget",
            "O_1_CONST_K6LOADTAILLATENCY",
            "DistributedKV_K6LoadTailLatency",
            80,
            4,
            2.2,
            96.0,
            "K6LoadTailLatencyLatencyBudget_spike_ramp_soak_Probe_098"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_099",
            "vu_arrival_open_memoryceiling",
            "O_LOG_N_K6LOADTAILLATENCY",
            "CloudInfra_K6LoadTailLatency",
            98,
            5,
            1.0,
            96.0,
            "K6LoadTailLatencyMemoryCeiling_vu_arrival_open_Probe_099"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_100",
            "db_pool_queue_regressioncheck",
            "O_N_LINEAR_K6LOADTAILLATENCY",
            "HyperScaleDB_K6LoadTailLatency",
            130,
            1,
            1.15,
            91.7,
            "K6LoadTailLatencyRegressionCheck_db_pool_queue_Probe_100"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_coordinated_omission_101",
            "coordinated_omission_zerodowntime",
            "O_N_LOG_N_K6LOADTAILLATENCY",
            "DevProductivity_K6LoadTailLatency",
            168,
            2,
            1.3,
            87.0,
            "K6LoadTailLatencyZeroDowntime_coordinated_omission_Probe_101"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_p99_knee_saturation_102",
            "p99_knee_saturation_staffreview",
            "O_N_SQRT_N_K6LOADTAILLATENCY",
            "RealTimeAds_K6LoadTailLatency",
            125,
            3,
            1.45,
            81.1,
            "K6LoadTailLatencyStaffReview_p99_knee_saturation_Probe_102"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_spike_ramp_soak_103",
            "spike_ramp_soak_edgeboundary",
            "O_N_2_QUAD_K6LOADTAILLATENCY",
            "DistributedKV_K6LoadTailLatency",
            195,
            4,
            1.6,
            72.4,
            "K6LoadTailLatencyEdgeBoundary_spike_ramp_soak_Probe_103"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_vu_arrival_open_104",
            "vu_arrival_open_faultrecovery",
            "O_1_CONST_K6LOADTAILLATENCY",
            "CloudInfra_K6LoadTailLatency",
            25,
            5,
            1.75,
            91.0,
            "K6LoadTailLatencyFaultRecovery_vu_arrival_open_Probe_104"
        ));
        batch.add(new K6LoadTailLatencyScenarioSpec(
            "k6_load_tail_latency_db_pool_queue_105",
            "db_pool_queue_shardrebalance",
            "O_LOG_N_K6LOADTAILLATENCY",
            "HyperScaleDB_K6LoadTailLatency",
            43,
            1,
            1.9,
            96.0,
            "K6LoadTailLatencyShardRebalance_db_pool_queue_Probe_105"
        ));
        return batch;
    }

    public double computeK6LoadTailLatencyCoordinatedOmissionMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for K6LoadTailLatency.coordinated_omission");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeK6LoadTailLatencyP99KneeSaturationMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for K6LoadTailLatency.p99_knee_saturation");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeK6LoadTailLatencySpikeRampSoakMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for K6LoadTailLatency.spike_ramp_soak");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeK6LoadTailLatencyVuArrivalOpenMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for K6LoadTailLatency.vu_arrival_open");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeK6LoadTailLatencyDbPoolQueueMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for K6LoadTailLatency.db_pool_queue");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
