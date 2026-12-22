package com.skillforge.curriculum.qualityengineering;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ChaosFaultInjectionCurriculumModule {

    public record ChaosFaultInjectionScenarioSpec(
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

    public record ChaosFaultInjectionEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<ChaosFaultInjectionScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, ChaosFaultInjectionScenarioSpec> registryIndex = new LinkedHashMap<>();

    public ChaosFaultInjectionCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<ChaosFaultInjectionScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public ChaosFaultInjectionEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<ChaosFaultInjectionScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new ChaosFaultInjectionEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<ChaosFaultInjectionScenarioSpec> loadPhaseOneEntries() {
        List<ChaosFaultInjectionScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_001",
            "steady_state_hypothesis_edgeboundary",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "CloudInfra_ChaosFaultInjection",
            33,
            2,
            1.15,
            96.0,
            "ChaosFaultInjectionEdgeBoundary_steady_state_hypothesis_Probe_001"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_002",
            "packet_blackhole_faultrecovery",
            "O_N_LINEAR_CHAOSFAULTINJECTION",
            "HyperScaleDB_ChaosFaultInjection",
            65,
            3,
            1.3,
            91.7,
            "ChaosFaultInjectionFaultRecovery_packet_blackhole_Probe_002"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_003",
            "clock_skew_drift_shardrebalance",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "DevProductivity_ChaosFaultInjection",
            103,
            4,
            1.45,
            87.0,
            "ChaosFaultInjectionShardRebalance_clock_skew_drift_Probe_003"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_004",
            "az_failover_drill_lockcontention",
            "O_N_SQRT_N_CHAOSFAULTINJECTION",
            "RealTimeAds_ChaosFaultInjection",
            145,
            5,
            1.6,
            81.1,
            "ChaosFaultInjectionLockContention_az_failover_drill_Probe_004"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_005",
            "blast_radius_abort_invariantaudit",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "DistributedKV_ChaosFaultInjection",
            215,
            1,
            1.75,
            72.4,
            "ChaosFaultInjectionInvariantAudit_blast_radius_abort_Probe_005"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_006",
            "steady_state_hypothesis_failoverdrill",
            "O_1_CONST_CHAOSFAULTINJECTION",
            "CloudInfra_ChaosFaultInjection",
            45,
            2,
            1.9,
            91.0,
            "ChaosFaultInjectionFailoverDrill_steady_state_hypothesis_Probe_006"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_007",
            "packet_blackhole_productiontrace",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "HyperScaleDB_ChaosFaultInjection",
            63,
            3,
            2.05,
            96.0,
            "ChaosFaultInjectionProductionTrace_packet_blackhole_Probe_007"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_008",
            "clock_skew_drift_baseline",
            "O_N_LINEAR_CHAOSFAULTINJECTION",
            "DevProductivity_ChaosFaultInjection",
            95,
            4,
            2.2,
            93.1,
            "ChaosFaultInjectionBaseline_clock_skew_drift_Probe_008"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_009",
            "az_failover_drill_streamingload",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "RealTimeAds_ChaosFaultInjection",
            133,
            5,
            1.0,
            88.4,
            "ChaosFaultInjectionStreamingLoad_az_failover_drill_Probe_009"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_010",
            "blast_radius_abort_scaleout",
            "O_N_SQRT_N_CHAOSFAULTINJECTION",
            "DistributedKV_ChaosFaultInjection",
            175,
            1,
            1.15,
            82.5,
            "ChaosFaultInjectionScaleOut_blast_radius_abort_Probe_010"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_011",
            "steady_state_hypothesis_latencybudget",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "CloudInfra_ChaosFaultInjection",
            245,
            2,
            1.3,
            73.8,
            "ChaosFaultInjectionLatencyBudget_steady_state_hypothesis_Probe_011"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_012",
            "packet_blackhole_memoryceiling",
            "O_1_CONST_CHAOSFAULTINJECTION",
            "HyperScaleDB_ChaosFaultInjection",
            75,
            3,
            1.45,
            92.4,
            "ChaosFaultInjectionMemoryCeiling_packet_blackhole_Probe_012"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_013",
            "clock_skew_drift_regressioncheck",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "DevProductivity_ChaosFaultInjection",
            93,
            4,
            1.6,
            89.4,
            "ChaosFaultInjectionRegressionCheck_clock_skew_drift_Probe_013"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_014",
            "az_failover_drill_zerodowntime",
            "O_N_LINEAR_CHAOSFAULTINJECTION",
            "RealTimeAds_ChaosFaultInjection",
            125,
            5,
            1.75,
            94.5,
            "ChaosFaultInjectionZeroDowntime_az_failover_drill_Probe_014"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_015",
            "blast_radius_abort_staffreview",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "DistributedKV_ChaosFaultInjection",
            163,
            1,
            1.9,
            89.8,
            "ChaosFaultInjectionStaffReview_blast_radius_abort_Probe_015"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_016",
            "steady_state_hypothesis_edgeboundary",
            "O_N_SQRT_N_CHAOSFAULTINJECTION",
            "CloudInfra_ChaosFaultInjection",
            205,
            2,
            2.05,
            83.9,
            "ChaosFaultInjectionEdgeBoundary_steady_state_hypothesis_Probe_016"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_017",
            "packet_blackhole_faultrecovery",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "HyperScaleDB_ChaosFaultInjection",
            190,
            3,
            2.2,
            75.2,
            "ChaosFaultInjectionFaultRecovery_packet_blackhole_Probe_017"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_018",
            "clock_skew_drift_shardrebalance",
            "O_1_CONST_CHAOSFAULTINJECTION",
            "DevProductivity_ChaosFaultInjection",
            20,
            4,
            1.0,
            93.8,
            "ChaosFaultInjectionShardRebalance_clock_skew_drift_Probe_018"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_019",
            "az_failover_drill_lockcontention",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "RealTimeAds_ChaosFaultInjection",
            38,
            5,
            1.15,
            90.8,
            "ChaosFaultInjectionLockContention_az_failover_drill_Probe_019"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_020",
            "blast_radius_abort_invariantaudit",
            "O_N_LINEAR_CHAOSFAULTINJECTION",
            "DistributedKV_ChaosFaultInjection",
            70,
            1,
            1.3,
            86.1,
            "ChaosFaultInjectionInvariantAudit_blast_radius_abort_Probe_020"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_021",
            "steady_state_hypothesis_failoverdrill",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "CloudInfra_ChaosFaultInjection",
            108,
            2,
            1.45,
            91.2,
            "ChaosFaultInjectionFailoverDrill_steady_state_hypothesis_Probe_021"
        ));
        return batch;
    }

    private static List<ChaosFaultInjectionScenarioSpec> loadPhaseTwoEntries() {
        List<ChaosFaultInjectionScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_022",
            "packet_blackhole_lockcontention",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "FinTechLedger_ChaosFaultInjection",
            215,
            3,
            1.6,
            78.0,
            "ChaosFaultInjectionLockContention_packet_blackhole_Probe_022"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_023",
            "clock_skew_drift_invariantaudit",
            "O_1_CONST_CHAOSFAULTINJECTION",
            "EdgeSecurity_ChaosFaultInjection",
            45,
            4,
            1.75,
            96.0,
            "ChaosFaultInjectionInvariantAudit_clock_skew_drift_Probe_023"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_024",
            "az_failover_drill_failoverdrill",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "CorePlatform_ChaosFaultInjection",
            63,
            5,
            1.9,
            93.6,
            "ChaosFaultInjectionFailoverDrill_az_failover_drill_Probe_024"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_025",
            "blast_radius_abort_productiontrace",
            "O_N_LINEAR_CHAOSFAULTINJECTION",
            "AutonomousML_ChaosFaultInjection",
            95,
            1,
            2.05,
            88.9,
            "ChaosFaultInjectionProductionTrace_blast_radius_abort_Probe_025"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_026",
            "steady_state_hypothesis_baseline",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "StreamIngest_ChaosFaultInjection",
            133,
            2,
            2.2,
            84.2,
            "ChaosFaultInjectionBaseline_steady_state_hypothesis_Probe_026"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_027",
            "packet_blackhole_streamingload",
            "O_N_SQRT_N_CHAOSFAULTINJECTION",
            "FinTechLedger_ChaosFaultInjection",
            175,
            3,
            1.0,
            78.3,
            "ChaosFaultInjectionStreamingLoad_packet_blackhole_Probe_027"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_028",
            "clock_skew_drift_scaleout",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "EdgeSecurity_ChaosFaultInjection",
            245,
            4,
            1.15,
            79.4,
            "ChaosFaultInjectionScaleOut_clock_skew_drift_Probe_028"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_029",
            "az_failover_drill_latencybudget",
            "O_1_CONST_CHAOSFAULTINJECTION",
            "CorePlatform_ChaosFaultInjection",
            75,
            5,
            1.3,
            96.0,
            "ChaosFaultInjectionLatencyBudget_az_failover_drill_Probe_029"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_030",
            "blast_radius_abort_memoryceiling",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "AutonomousML_ChaosFaultInjection",
            93,
            1,
            1.45,
            95.0,
            "ChaosFaultInjectionMemoryCeiling_blast_radius_abort_Probe_030"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_031",
            "steady_state_hypothesis_regressioncheck",
            "O_N_LINEAR_CHAOSFAULTINJECTION",
            "StreamIngest_ChaosFaultInjection",
            125,
            2,
            1.6,
            90.3,
            "ChaosFaultInjectionRegressionCheck_steady_state_hypothesis_Probe_031"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_032",
            "packet_blackhole_zerodowntime",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "FinTechLedger_ChaosFaultInjection",
            163,
            3,
            1.75,
            85.6,
            "ChaosFaultInjectionZeroDowntime_packet_blackhole_Probe_032"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_033",
            "clock_skew_drift_staffreview",
            "O_N_SQRT_N_CHAOSFAULTINJECTION",
            "EdgeSecurity_ChaosFaultInjection",
            205,
            4,
            1.9,
            79.7,
            "ChaosFaultInjectionStaffReview_clock_skew_drift_Probe_033"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_034",
            "az_failover_drill_edgeboundary",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "CorePlatform_ChaosFaultInjection",
            190,
            5,
            2.05,
            71.0,
            "ChaosFaultInjectionEdgeBoundary_az_failover_drill_Probe_034"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_035",
            "blast_radius_abort_faultrecovery",
            "O_1_CONST_CHAOSFAULTINJECTION",
            "AutonomousML_ChaosFaultInjection",
            20,
            1,
            2.2,
            96.0,
            "ChaosFaultInjectionFaultRecovery_blast_radius_abort_Probe_035"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_036",
            "steady_state_hypothesis_shardrebalance",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "StreamIngest_ChaosFaultInjection",
            38,
            2,
            1.0,
            96.0,
            "ChaosFaultInjectionShardRebalance_steady_state_hypothesis_Probe_036"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_037",
            "packet_blackhole_lockcontention",
            "O_N_LINEAR_CHAOSFAULTINJECTION",
            "FinTechLedger_ChaosFaultInjection",
            70,
            3,
            1.15,
            91.7,
            "ChaosFaultInjectionLockContention_packet_blackhole_Probe_037"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_038",
            "clock_skew_drift_invariantaudit",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "EdgeSecurity_ChaosFaultInjection",
            108,
            4,
            1.3,
            87.0,
            "ChaosFaultInjectionInvariantAudit_clock_skew_drift_Probe_038"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_039",
            "az_failover_drill_failoverdrill",
            "O_N_SQRT_N_CHAOSFAULTINJECTION",
            "CorePlatform_ChaosFaultInjection",
            150,
            5,
            1.45,
            81.1,
            "ChaosFaultInjectionFailoverDrill_az_failover_drill_Probe_039"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_040",
            "blast_radius_abort_productiontrace",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "AutonomousML_ChaosFaultInjection",
            220,
            1,
            1.6,
            72.4,
            "ChaosFaultInjectionProductionTrace_blast_radius_abort_Probe_040"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_041",
            "steady_state_hypothesis_baseline",
            "O_1_CONST_CHAOSFAULTINJECTION",
            "StreamIngest_ChaosFaultInjection",
            50,
            2,
            1.75,
            91.0,
            "ChaosFaultInjectionBaseline_steady_state_hypothesis_Probe_041"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_042",
            "packet_blackhole_streamingload",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "FinTechLedger_ChaosFaultInjection",
            68,
            3,
            1.9,
            96.0,
            "ChaosFaultInjectionStreamingLoad_packet_blackhole_Probe_042"
        ));
        return batch;
    }

    private static List<ChaosFaultInjectionScenarioSpec> loadPhaseThreeEntries() {
        List<ChaosFaultInjectionScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_043",
            "clock_skew_drift_productiontrace",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "RealTimeAds_ChaosFaultInjection",
            133,
            4,
            2.05,
            89.8,
            "ChaosFaultInjectionProductionTrace_clock_skew_drift_Probe_043"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_044",
            "az_failover_drill_baseline",
            "O_N_SQRT_N_CHAOSFAULTINJECTION",
            "DistributedKV_ChaosFaultInjection",
            175,
            5,
            2.2,
            83.9,
            "ChaosFaultInjectionBaseline_az_failover_drill_Probe_044"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_045",
            "blast_radius_abort_streamingload",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "CloudInfra_ChaosFaultInjection",
            245,
            1,
            1.0,
            75.2,
            "ChaosFaultInjectionStreamingLoad_blast_radius_abort_Probe_045"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_046",
            "steady_state_hypothesis_scaleout",
            "O_1_CONST_CHAOSFAULTINJECTION",
            "HyperScaleDB_ChaosFaultInjection",
            75,
            2,
            1.15,
            93.8,
            "ChaosFaultInjectionScaleOut_steady_state_hypothesis_Probe_046"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_047",
            "packet_blackhole_latencybudget",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "DevProductivity_ChaosFaultInjection",
            93,
            3,
            1.3,
            90.8,
            "ChaosFaultInjectionLatencyBudget_packet_blackhole_Probe_047"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_048",
            "clock_skew_drift_memoryceiling",
            "O_N_LINEAR_CHAOSFAULTINJECTION",
            "RealTimeAds_ChaosFaultInjection",
            125,
            4,
            1.45,
            86.1,
            "ChaosFaultInjectionMemoryCeiling_clock_skew_drift_Probe_048"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_049",
            "az_failover_drill_regressioncheck",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "DistributedKV_ChaosFaultInjection",
            163,
            5,
            1.6,
            91.2,
            "ChaosFaultInjectionRegressionCheck_az_failover_drill_Probe_049"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_050",
            "blast_radius_abort_zerodowntime",
            "O_N_SQRT_N_CHAOSFAULTINJECTION",
            "CloudInfra_ChaosFaultInjection",
            205,
            1,
            1.75,
            85.3,
            "ChaosFaultInjectionZeroDowntime_blast_radius_abort_Probe_050"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_051",
            "steady_state_hypothesis_staffreview",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "HyperScaleDB_ChaosFaultInjection",
            190,
            2,
            1.9,
            76.6,
            "ChaosFaultInjectionStaffReview_steady_state_hypothesis_Probe_051"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_052",
            "packet_blackhole_edgeboundary",
            "O_1_CONST_CHAOSFAULTINJECTION",
            "DevProductivity_ChaosFaultInjection",
            20,
            3,
            2.05,
            95.2,
            "ChaosFaultInjectionEdgeBoundary_packet_blackhole_Probe_052"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_053",
            "clock_skew_drift_faultrecovery",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "RealTimeAds_ChaosFaultInjection",
            38,
            4,
            2.2,
            92.2,
            "ChaosFaultInjectionFaultRecovery_clock_skew_drift_Probe_053"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_054",
            "az_failover_drill_shardrebalance",
            "O_N_LINEAR_CHAOSFAULTINJECTION",
            "DistributedKV_ChaosFaultInjection",
            70,
            5,
            1.0,
            87.5,
            "ChaosFaultInjectionShardRebalance_az_failover_drill_Probe_054"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_055",
            "blast_radius_abort_lockcontention",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "CloudInfra_ChaosFaultInjection",
            108,
            1,
            1.15,
            82.8,
            "ChaosFaultInjectionLockContention_blast_radius_abort_Probe_055"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_056",
            "steady_state_hypothesis_invariantaudit",
            "O_N_SQRT_N_CHAOSFAULTINJECTION",
            "HyperScaleDB_ChaosFaultInjection",
            150,
            2,
            1.3,
            86.7,
            "ChaosFaultInjectionInvariantAudit_steady_state_hypothesis_Probe_056"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_057",
            "packet_blackhole_failoverdrill",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "DevProductivity_ChaosFaultInjection",
            220,
            3,
            1.45,
            78.0,
            "ChaosFaultInjectionFailoverDrill_packet_blackhole_Probe_057"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_058",
            "clock_skew_drift_productiontrace",
            "O_1_CONST_CHAOSFAULTINJECTION",
            "RealTimeAds_ChaosFaultInjection",
            50,
            4,
            1.6,
            96.0,
            "ChaosFaultInjectionProductionTrace_clock_skew_drift_Probe_058"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_059",
            "az_failover_drill_baseline",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "DistributedKV_ChaosFaultInjection",
            68,
            5,
            1.75,
            93.6,
            "ChaosFaultInjectionBaseline_az_failover_drill_Probe_059"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_060",
            "blast_radius_abort_streamingload",
            "O_N_LINEAR_CHAOSFAULTINJECTION",
            "CloudInfra_ChaosFaultInjection",
            100,
            1,
            1.9,
            88.9,
            "ChaosFaultInjectionStreamingLoad_blast_radius_abort_Probe_060"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_061",
            "steady_state_hypothesis_scaleout",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "HyperScaleDB_ChaosFaultInjection",
            138,
            2,
            2.05,
            84.2,
            "ChaosFaultInjectionScaleOut_steady_state_hypothesis_Probe_061"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_062",
            "packet_blackhole_latencybudget",
            "O_N_SQRT_N_CHAOSFAULTINJECTION",
            "DevProductivity_ChaosFaultInjection",
            180,
            3,
            2.2,
            78.3,
            "ChaosFaultInjectionLatencyBudget_packet_blackhole_Probe_062"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_063",
            "clock_skew_drift_memoryceiling",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "RealTimeAds_ChaosFaultInjection",
            250,
            4,
            1.0,
            79.4,
            "ChaosFaultInjectionMemoryCeiling_clock_skew_drift_Probe_063"
        ));
        return batch;
    }

    private static List<ChaosFaultInjectionScenarioSpec> loadPhaseFourEntries() {
        List<ChaosFaultInjectionScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_064",
            "az_failover_drill_scaleout",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "AutonomousML_ChaosFaultInjection",
            93,
            5,
            1.15,
            96.0,
            "ChaosFaultInjectionScaleOut_az_failover_drill_Probe_064"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_065",
            "blast_radius_abort_latencybudget",
            "O_N_LINEAR_CHAOSFAULTINJECTION",
            "StreamIngest_ChaosFaultInjection",
            125,
            1,
            1.3,
            91.7,
            "ChaosFaultInjectionLatencyBudget_blast_radius_abort_Probe_065"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_066",
            "steady_state_hypothesis_memoryceiling",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "FinTechLedger_ChaosFaultInjection",
            163,
            2,
            1.45,
            87.0,
            "ChaosFaultInjectionMemoryCeiling_steady_state_hypothesis_Probe_066"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_067",
            "packet_blackhole_regressioncheck",
            "O_N_SQRT_N_CHAOSFAULTINJECTION",
            "EdgeSecurity_ChaosFaultInjection",
            205,
            3,
            1.6,
            81.1,
            "ChaosFaultInjectionRegressionCheck_packet_blackhole_Probe_067"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_068",
            "clock_skew_drift_zerodowntime",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "CorePlatform_ChaosFaultInjection",
            190,
            4,
            1.75,
            72.4,
            "ChaosFaultInjectionZeroDowntime_clock_skew_drift_Probe_068"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_069",
            "az_failover_drill_staffreview",
            "O_1_CONST_CHAOSFAULTINJECTION",
            "AutonomousML_ChaosFaultInjection",
            20,
            5,
            1.9,
            91.0,
            "ChaosFaultInjectionStaffReview_az_failover_drill_Probe_069"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_070",
            "blast_radius_abort_edgeboundary",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "StreamIngest_ChaosFaultInjection",
            38,
            1,
            2.05,
            96.0,
            "ChaosFaultInjectionEdgeBoundary_blast_radius_abort_Probe_070"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_071",
            "steady_state_hypothesis_faultrecovery",
            "O_N_LINEAR_CHAOSFAULTINJECTION",
            "FinTechLedger_ChaosFaultInjection",
            70,
            2,
            2.2,
            93.1,
            "ChaosFaultInjectionFaultRecovery_steady_state_hypothesis_Probe_071"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_072",
            "packet_blackhole_shardrebalance",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "EdgeSecurity_ChaosFaultInjection",
            108,
            3,
            1.0,
            88.4,
            "ChaosFaultInjectionShardRebalance_packet_blackhole_Probe_072"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_073",
            "clock_skew_drift_lockcontention",
            "O_N_SQRT_N_CHAOSFAULTINJECTION",
            "CorePlatform_ChaosFaultInjection",
            150,
            4,
            1.15,
            82.5,
            "ChaosFaultInjectionLockContention_clock_skew_drift_Probe_073"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_074",
            "az_failover_drill_invariantaudit",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "AutonomousML_ChaosFaultInjection",
            220,
            5,
            1.3,
            73.8,
            "ChaosFaultInjectionInvariantAudit_az_failover_drill_Probe_074"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_075",
            "blast_radius_abort_failoverdrill",
            "O_1_CONST_CHAOSFAULTINJECTION",
            "StreamIngest_ChaosFaultInjection",
            50,
            1,
            1.45,
            92.4,
            "ChaosFaultInjectionFailoverDrill_blast_radius_abort_Probe_075"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_076",
            "steady_state_hypothesis_productiontrace",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "FinTechLedger_ChaosFaultInjection",
            68,
            2,
            1.6,
            89.4,
            "ChaosFaultInjectionProductionTrace_steady_state_hypothesis_Probe_076"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_077",
            "packet_blackhole_baseline",
            "O_N_LINEAR_CHAOSFAULTINJECTION",
            "EdgeSecurity_ChaosFaultInjection",
            100,
            3,
            1.75,
            94.5,
            "ChaosFaultInjectionBaseline_packet_blackhole_Probe_077"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_078",
            "clock_skew_drift_streamingload",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "CorePlatform_ChaosFaultInjection",
            138,
            4,
            1.9,
            89.8,
            "ChaosFaultInjectionStreamingLoad_clock_skew_drift_Probe_078"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_079",
            "az_failover_drill_scaleout",
            "O_N_SQRT_N_CHAOSFAULTINJECTION",
            "AutonomousML_ChaosFaultInjection",
            180,
            5,
            2.05,
            83.9,
            "ChaosFaultInjectionScaleOut_az_failover_drill_Probe_079"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_080",
            "blast_radius_abort_latencybudget",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "StreamIngest_ChaosFaultInjection",
            250,
            1,
            2.2,
            75.2,
            "ChaosFaultInjectionLatencyBudget_blast_radius_abort_Probe_080"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_081",
            "steady_state_hypothesis_memoryceiling",
            "O_1_CONST_CHAOSFAULTINJECTION",
            "FinTechLedger_ChaosFaultInjection",
            80,
            2,
            1.0,
            93.8,
            "ChaosFaultInjectionMemoryCeiling_steady_state_hypothesis_Probe_081"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_082",
            "packet_blackhole_regressioncheck",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "EdgeSecurity_ChaosFaultInjection",
            98,
            3,
            1.15,
            90.8,
            "ChaosFaultInjectionRegressionCheck_packet_blackhole_Probe_082"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_083",
            "clock_skew_drift_zerodowntime",
            "O_N_LINEAR_CHAOSFAULTINJECTION",
            "CorePlatform_ChaosFaultInjection",
            130,
            4,
            1.3,
            86.1,
            "ChaosFaultInjectionZeroDowntime_clock_skew_drift_Probe_083"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_084",
            "az_failover_drill_staffreview",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "AutonomousML_ChaosFaultInjection",
            168,
            5,
            1.45,
            91.2,
            "ChaosFaultInjectionStaffReview_az_failover_drill_Probe_084"
        ));
        return batch;
    }

    private static List<ChaosFaultInjectionScenarioSpec> loadPhaseFiveEntries() {
        List<ChaosFaultInjectionScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_085",
            "blast_radius_abort_regressioncheck",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "HyperScaleDB_ChaosFaultInjection",
            190,
            1,
            1.6,
            78.0,
            "ChaosFaultInjectionRegressionCheck_blast_radius_abort_Probe_085"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_086",
            "steady_state_hypothesis_zerodowntime",
            "O_1_CONST_CHAOSFAULTINJECTION",
            "DevProductivity_ChaosFaultInjection",
            20,
            2,
            1.75,
            96.0,
            "ChaosFaultInjectionZeroDowntime_steady_state_hypothesis_Probe_086"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_087",
            "packet_blackhole_staffreview",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "RealTimeAds_ChaosFaultInjection",
            38,
            3,
            1.9,
            93.6,
            "ChaosFaultInjectionStaffReview_packet_blackhole_Probe_087"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_088",
            "clock_skew_drift_edgeboundary",
            "O_N_LINEAR_CHAOSFAULTINJECTION",
            "DistributedKV_ChaosFaultInjection",
            70,
            4,
            2.05,
            88.9,
            "ChaosFaultInjectionEdgeBoundary_clock_skew_drift_Probe_088"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_089",
            "az_failover_drill_faultrecovery",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "CloudInfra_ChaosFaultInjection",
            108,
            5,
            2.2,
            84.2,
            "ChaosFaultInjectionFaultRecovery_az_failover_drill_Probe_089"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_090",
            "blast_radius_abort_shardrebalance",
            "O_N_SQRT_N_CHAOSFAULTINJECTION",
            "HyperScaleDB_ChaosFaultInjection",
            150,
            1,
            1.0,
            78.3,
            "ChaosFaultInjectionShardRebalance_blast_radius_abort_Probe_090"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_091",
            "steady_state_hypothesis_lockcontention",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "DevProductivity_ChaosFaultInjection",
            220,
            2,
            1.15,
            79.4,
            "ChaosFaultInjectionLockContention_steady_state_hypothesis_Probe_091"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_092",
            "packet_blackhole_invariantaudit",
            "O_1_CONST_CHAOSFAULTINJECTION",
            "RealTimeAds_ChaosFaultInjection",
            50,
            3,
            1.3,
            96.0,
            "ChaosFaultInjectionInvariantAudit_packet_blackhole_Probe_092"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_093",
            "clock_skew_drift_failoverdrill",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "DistributedKV_ChaosFaultInjection",
            68,
            4,
            1.45,
            95.0,
            "ChaosFaultInjectionFailoverDrill_clock_skew_drift_Probe_093"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_094",
            "az_failover_drill_productiontrace",
            "O_N_LINEAR_CHAOSFAULTINJECTION",
            "CloudInfra_ChaosFaultInjection",
            100,
            5,
            1.6,
            90.3,
            "ChaosFaultInjectionProductionTrace_az_failover_drill_Probe_094"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_095",
            "blast_radius_abort_baseline",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "HyperScaleDB_ChaosFaultInjection",
            138,
            1,
            1.75,
            85.6,
            "ChaosFaultInjectionBaseline_blast_radius_abort_Probe_095"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_096",
            "steady_state_hypothesis_streamingload",
            "O_N_SQRT_N_CHAOSFAULTINJECTION",
            "DevProductivity_ChaosFaultInjection",
            180,
            2,
            1.9,
            79.7,
            "ChaosFaultInjectionStreamingLoad_steady_state_hypothesis_Probe_096"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_097",
            "packet_blackhole_scaleout",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "RealTimeAds_ChaosFaultInjection",
            250,
            3,
            2.05,
            71.0,
            "ChaosFaultInjectionScaleOut_packet_blackhole_Probe_097"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_098",
            "clock_skew_drift_latencybudget",
            "O_1_CONST_CHAOSFAULTINJECTION",
            "DistributedKV_ChaosFaultInjection",
            80,
            4,
            2.2,
            96.0,
            "ChaosFaultInjectionLatencyBudget_clock_skew_drift_Probe_098"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_099",
            "az_failover_drill_memoryceiling",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "CloudInfra_ChaosFaultInjection",
            98,
            5,
            1.0,
            96.0,
            "ChaosFaultInjectionMemoryCeiling_az_failover_drill_Probe_099"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_100",
            "blast_radius_abort_regressioncheck",
            "O_N_LINEAR_CHAOSFAULTINJECTION",
            "HyperScaleDB_ChaosFaultInjection",
            130,
            1,
            1.15,
            91.7,
            "ChaosFaultInjectionRegressionCheck_blast_radius_abort_Probe_100"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_steady_state_hypothesis_101",
            "steady_state_hypothesis_zerodowntime",
            "O_N_LOG_N_CHAOSFAULTINJECTION",
            "DevProductivity_ChaosFaultInjection",
            168,
            2,
            1.3,
            87.0,
            "ChaosFaultInjectionZeroDowntime_steady_state_hypothesis_Probe_101"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_packet_blackhole_102",
            "packet_blackhole_staffreview",
            "O_N_SQRT_N_CHAOSFAULTINJECTION",
            "RealTimeAds_ChaosFaultInjection",
            125,
            3,
            1.45,
            81.1,
            "ChaosFaultInjectionStaffReview_packet_blackhole_Probe_102"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_clock_skew_drift_103",
            "clock_skew_drift_edgeboundary",
            "O_N_2_QUAD_CHAOSFAULTINJECTION",
            "DistributedKV_ChaosFaultInjection",
            195,
            4,
            1.6,
            72.4,
            "ChaosFaultInjectionEdgeBoundary_clock_skew_drift_Probe_103"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_az_failover_drill_104",
            "az_failover_drill_faultrecovery",
            "O_1_CONST_CHAOSFAULTINJECTION",
            "CloudInfra_ChaosFaultInjection",
            25,
            5,
            1.75,
            91.0,
            "ChaosFaultInjectionFaultRecovery_az_failover_drill_Probe_104"
        ));
        batch.add(new ChaosFaultInjectionScenarioSpec(
            "chaos_fault_injection_blast_radius_abort_105",
            "blast_radius_abort_shardrebalance",
            "O_LOG_N_CHAOSFAULTINJECTION",
            "HyperScaleDB_ChaosFaultInjection",
            43,
            1,
            1.9,
            96.0,
            "ChaosFaultInjectionShardRebalance_blast_radius_abort_Probe_105"
        ));
        return batch;
    }

    public double computeChaosFaultInjectionSteadyStateHypothesisMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ChaosFaultInjection.steady_state_hypothesis");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeChaosFaultInjectionPacketBlackholeMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ChaosFaultInjection.packet_blackhole");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeChaosFaultInjectionClockSkewDriftMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ChaosFaultInjection.clock_skew_drift");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeChaosFaultInjectionAzFailoverDrillMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ChaosFaultInjection.az_failover_drill");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeChaosFaultInjectionBlastRadiusAbortMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ChaosFaultInjection.blast_radius_abort");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
