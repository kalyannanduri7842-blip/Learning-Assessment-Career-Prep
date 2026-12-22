package com.skillforge.curriculum.dynamicprogramming;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class BitmaskTspTourCurriculumModule {

    public record BitmaskTspTourScenarioSpec(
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

    public record BitmaskTspTourEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<BitmaskTspTourScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, BitmaskTspTourScenarioSpec> registryIndex = new LinkedHashMap<>();

    public BitmaskTspTourCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<BitmaskTspTourScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public BitmaskTspTourEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<BitmaskTspTourScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new BitmaskTspTourEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<BitmaskTspTourScenarioSpec> loadPhaseOneEntries() {
        List<BitmaskTspTourScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_001",
            "bitmask_state_edgeboundary",
            "O_LOG_N_BITMASKTSPTOUR",
            "CloudInfra_BitmaskTspTour",
            33,
            2,
            1.15,
            96.0,
            "BitmaskTspTourEdgeBoundary_bitmask_state_Probe_001"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_002",
            "hamiltonian_tour_faultrecovery",
            "O_N_LINEAR_BITMASKTSPTOUR",
            "HyperScaleDB_BitmaskTspTour",
            65,
            3,
            1.3,
            91.7,
            "BitmaskTspTourFaultRecovery_hamiltonian_tour_Probe_002"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_003",
            "sos_dp_shardrebalance",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "DevProductivity_BitmaskTspTour",
            103,
            4,
            1.45,
            87.0,
            "BitmaskTspTourShardRebalance_sos_dp_Probe_003"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_004",
            "broken_profile_lockcontention",
            "O_N_SQRT_N_BITMASKTSPTOUR",
            "RealTimeAds_BitmaskTspTour",
            145,
            5,
            1.6,
            81.1,
            "BitmaskTspTourLockContention_broken_profile_Probe_004"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_005",
            "subset_transition_invariantaudit",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "DistributedKV_BitmaskTspTour",
            215,
            1,
            1.75,
            72.4,
            "BitmaskTspTourInvariantAudit_subset_transition_Probe_005"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_006",
            "bitmask_state_failoverdrill",
            "O_1_CONST_BITMASKTSPTOUR",
            "CloudInfra_BitmaskTspTour",
            45,
            2,
            1.9,
            91.0,
            "BitmaskTspTourFailoverDrill_bitmask_state_Probe_006"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_007",
            "hamiltonian_tour_productiontrace",
            "O_LOG_N_BITMASKTSPTOUR",
            "HyperScaleDB_BitmaskTspTour",
            63,
            3,
            2.05,
            96.0,
            "BitmaskTspTourProductionTrace_hamiltonian_tour_Probe_007"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_008",
            "sos_dp_baseline",
            "O_N_LINEAR_BITMASKTSPTOUR",
            "DevProductivity_BitmaskTspTour",
            95,
            4,
            2.2,
            93.1,
            "BitmaskTspTourBaseline_sos_dp_Probe_008"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_009",
            "broken_profile_streamingload",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "RealTimeAds_BitmaskTspTour",
            133,
            5,
            1.0,
            88.4,
            "BitmaskTspTourStreamingLoad_broken_profile_Probe_009"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_010",
            "subset_transition_scaleout",
            "O_N_SQRT_N_BITMASKTSPTOUR",
            "DistributedKV_BitmaskTspTour",
            175,
            1,
            1.15,
            82.5,
            "BitmaskTspTourScaleOut_subset_transition_Probe_010"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_011",
            "bitmask_state_latencybudget",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "CloudInfra_BitmaskTspTour",
            245,
            2,
            1.3,
            73.8,
            "BitmaskTspTourLatencyBudget_bitmask_state_Probe_011"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_012",
            "hamiltonian_tour_memoryceiling",
            "O_1_CONST_BITMASKTSPTOUR",
            "HyperScaleDB_BitmaskTspTour",
            75,
            3,
            1.45,
            92.4,
            "BitmaskTspTourMemoryCeiling_hamiltonian_tour_Probe_012"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_013",
            "sos_dp_regressioncheck",
            "O_LOG_N_BITMASKTSPTOUR",
            "DevProductivity_BitmaskTspTour",
            93,
            4,
            1.6,
            89.4,
            "BitmaskTspTourRegressionCheck_sos_dp_Probe_013"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_014",
            "broken_profile_zerodowntime",
            "O_N_LINEAR_BITMASKTSPTOUR",
            "RealTimeAds_BitmaskTspTour",
            125,
            5,
            1.75,
            94.5,
            "BitmaskTspTourZeroDowntime_broken_profile_Probe_014"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_015",
            "subset_transition_staffreview",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "DistributedKV_BitmaskTspTour",
            163,
            1,
            1.9,
            89.8,
            "BitmaskTspTourStaffReview_subset_transition_Probe_015"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_016",
            "bitmask_state_edgeboundary",
            "O_N_SQRT_N_BITMASKTSPTOUR",
            "CloudInfra_BitmaskTspTour",
            205,
            2,
            2.05,
            83.9,
            "BitmaskTspTourEdgeBoundary_bitmask_state_Probe_016"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_017",
            "hamiltonian_tour_faultrecovery",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "HyperScaleDB_BitmaskTspTour",
            190,
            3,
            2.2,
            75.2,
            "BitmaskTspTourFaultRecovery_hamiltonian_tour_Probe_017"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_018",
            "sos_dp_shardrebalance",
            "O_1_CONST_BITMASKTSPTOUR",
            "DevProductivity_BitmaskTspTour",
            20,
            4,
            1.0,
            93.8,
            "BitmaskTspTourShardRebalance_sos_dp_Probe_018"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_019",
            "broken_profile_lockcontention",
            "O_LOG_N_BITMASKTSPTOUR",
            "RealTimeAds_BitmaskTspTour",
            38,
            5,
            1.15,
            90.8,
            "BitmaskTspTourLockContention_broken_profile_Probe_019"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_020",
            "subset_transition_invariantaudit",
            "O_N_LINEAR_BITMASKTSPTOUR",
            "DistributedKV_BitmaskTspTour",
            70,
            1,
            1.3,
            86.1,
            "BitmaskTspTourInvariantAudit_subset_transition_Probe_020"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_021",
            "bitmask_state_failoverdrill",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "CloudInfra_BitmaskTspTour",
            108,
            2,
            1.45,
            91.2,
            "BitmaskTspTourFailoverDrill_bitmask_state_Probe_021"
        ));
        return batch;
    }

    private static List<BitmaskTspTourScenarioSpec> loadPhaseTwoEntries() {
        List<BitmaskTspTourScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_022",
            "hamiltonian_tour_lockcontention",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "FinTechLedger_BitmaskTspTour",
            215,
            3,
            1.6,
            78.0,
            "BitmaskTspTourLockContention_hamiltonian_tour_Probe_022"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_023",
            "sos_dp_invariantaudit",
            "O_1_CONST_BITMASKTSPTOUR",
            "EdgeSecurity_BitmaskTspTour",
            45,
            4,
            1.75,
            96.0,
            "BitmaskTspTourInvariantAudit_sos_dp_Probe_023"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_024",
            "broken_profile_failoverdrill",
            "O_LOG_N_BITMASKTSPTOUR",
            "CorePlatform_BitmaskTspTour",
            63,
            5,
            1.9,
            93.6,
            "BitmaskTspTourFailoverDrill_broken_profile_Probe_024"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_025",
            "subset_transition_productiontrace",
            "O_N_LINEAR_BITMASKTSPTOUR",
            "AutonomousML_BitmaskTspTour",
            95,
            1,
            2.05,
            88.9,
            "BitmaskTspTourProductionTrace_subset_transition_Probe_025"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_026",
            "bitmask_state_baseline",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "StreamIngest_BitmaskTspTour",
            133,
            2,
            2.2,
            84.2,
            "BitmaskTspTourBaseline_bitmask_state_Probe_026"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_027",
            "hamiltonian_tour_streamingload",
            "O_N_SQRT_N_BITMASKTSPTOUR",
            "FinTechLedger_BitmaskTspTour",
            175,
            3,
            1.0,
            78.3,
            "BitmaskTspTourStreamingLoad_hamiltonian_tour_Probe_027"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_028",
            "sos_dp_scaleout",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "EdgeSecurity_BitmaskTspTour",
            245,
            4,
            1.15,
            79.4,
            "BitmaskTspTourScaleOut_sos_dp_Probe_028"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_029",
            "broken_profile_latencybudget",
            "O_1_CONST_BITMASKTSPTOUR",
            "CorePlatform_BitmaskTspTour",
            75,
            5,
            1.3,
            96.0,
            "BitmaskTspTourLatencyBudget_broken_profile_Probe_029"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_030",
            "subset_transition_memoryceiling",
            "O_LOG_N_BITMASKTSPTOUR",
            "AutonomousML_BitmaskTspTour",
            93,
            1,
            1.45,
            95.0,
            "BitmaskTspTourMemoryCeiling_subset_transition_Probe_030"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_031",
            "bitmask_state_regressioncheck",
            "O_N_LINEAR_BITMASKTSPTOUR",
            "StreamIngest_BitmaskTspTour",
            125,
            2,
            1.6,
            90.3,
            "BitmaskTspTourRegressionCheck_bitmask_state_Probe_031"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_032",
            "hamiltonian_tour_zerodowntime",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "FinTechLedger_BitmaskTspTour",
            163,
            3,
            1.75,
            85.6,
            "BitmaskTspTourZeroDowntime_hamiltonian_tour_Probe_032"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_033",
            "sos_dp_staffreview",
            "O_N_SQRT_N_BITMASKTSPTOUR",
            "EdgeSecurity_BitmaskTspTour",
            205,
            4,
            1.9,
            79.7,
            "BitmaskTspTourStaffReview_sos_dp_Probe_033"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_034",
            "broken_profile_edgeboundary",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "CorePlatform_BitmaskTspTour",
            190,
            5,
            2.05,
            71.0,
            "BitmaskTspTourEdgeBoundary_broken_profile_Probe_034"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_035",
            "subset_transition_faultrecovery",
            "O_1_CONST_BITMASKTSPTOUR",
            "AutonomousML_BitmaskTspTour",
            20,
            1,
            2.2,
            96.0,
            "BitmaskTspTourFaultRecovery_subset_transition_Probe_035"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_036",
            "bitmask_state_shardrebalance",
            "O_LOG_N_BITMASKTSPTOUR",
            "StreamIngest_BitmaskTspTour",
            38,
            2,
            1.0,
            96.0,
            "BitmaskTspTourShardRebalance_bitmask_state_Probe_036"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_037",
            "hamiltonian_tour_lockcontention",
            "O_N_LINEAR_BITMASKTSPTOUR",
            "FinTechLedger_BitmaskTspTour",
            70,
            3,
            1.15,
            91.7,
            "BitmaskTspTourLockContention_hamiltonian_tour_Probe_037"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_038",
            "sos_dp_invariantaudit",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "EdgeSecurity_BitmaskTspTour",
            108,
            4,
            1.3,
            87.0,
            "BitmaskTspTourInvariantAudit_sos_dp_Probe_038"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_039",
            "broken_profile_failoverdrill",
            "O_N_SQRT_N_BITMASKTSPTOUR",
            "CorePlatform_BitmaskTspTour",
            150,
            5,
            1.45,
            81.1,
            "BitmaskTspTourFailoverDrill_broken_profile_Probe_039"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_040",
            "subset_transition_productiontrace",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "AutonomousML_BitmaskTspTour",
            220,
            1,
            1.6,
            72.4,
            "BitmaskTspTourProductionTrace_subset_transition_Probe_040"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_041",
            "bitmask_state_baseline",
            "O_1_CONST_BITMASKTSPTOUR",
            "StreamIngest_BitmaskTspTour",
            50,
            2,
            1.75,
            91.0,
            "BitmaskTspTourBaseline_bitmask_state_Probe_041"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_042",
            "hamiltonian_tour_streamingload",
            "O_LOG_N_BITMASKTSPTOUR",
            "FinTechLedger_BitmaskTspTour",
            68,
            3,
            1.9,
            96.0,
            "BitmaskTspTourStreamingLoad_hamiltonian_tour_Probe_042"
        ));
        return batch;
    }

    private static List<BitmaskTspTourScenarioSpec> loadPhaseThreeEntries() {
        List<BitmaskTspTourScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_043",
            "sos_dp_productiontrace",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "RealTimeAds_BitmaskTspTour",
            133,
            4,
            2.05,
            89.8,
            "BitmaskTspTourProductionTrace_sos_dp_Probe_043"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_044",
            "broken_profile_baseline",
            "O_N_SQRT_N_BITMASKTSPTOUR",
            "DistributedKV_BitmaskTspTour",
            175,
            5,
            2.2,
            83.9,
            "BitmaskTspTourBaseline_broken_profile_Probe_044"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_045",
            "subset_transition_streamingload",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "CloudInfra_BitmaskTspTour",
            245,
            1,
            1.0,
            75.2,
            "BitmaskTspTourStreamingLoad_subset_transition_Probe_045"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_046",
            "bitmask_state_scaleout",
            "O_1_CONST_BITMASKTSPTOUR",
            "HyperScaleDB_BitmaskTspTour",
            75,
            2,
            1.15,
            93.8,
            "BitmaskTspTourScaleOut_bitmask_state_Probe_046"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_047",
            "hamiltonian_tour_latencybudget",
            "O_LOG_N_BITMASKTSPTOUR",
            "DevProductivity_BitmaskTspTour",
            93,
            3,
            1.3,
            90.8,
            "BitmaskTspTourLatencyBudget_hamiltonian_tour_Probe_047"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_048",
            "sos_dp_memoryceiling",
            "O_N_LINEAR_BITMASKTSPTOUR",
            "RealTimeAds_BitmaskTspTour",
            125,
            4,
            1.45,
            86.1,
            "BitmaskTspTourMemoryCeiling_sos_dp_Probe_048"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_049",
            "broken_profile_regressioncheck",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "DistributedKV_BitmaskTspTour",
            163,
            5,
            1.6,
            91.2,
            "BitmaskTspTourRegressionCheck_broken_profile_Probe_049"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_050",
            "subset_transition_zerodowntime",
            "O_N_SQRT_N_BITMASKTSPTOUR",
            "CloudInfra_BitmaskTspTour",
            205,
            1,
            1.75,
            85.3,
            "BitmaskTspTourZeroDowntime_subset_transition_Probe_050"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_051",
            "bitmask_state_staffreview",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "HyperScaleDB_BitmaskTspTour",
            190,
            2,
            1.9,
            76.6,
            "BitmaskTspTourStaffReview_bitmask_state_Probe_051"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_052",
            "hamiltonian_tour_edgeboundary",
            "O_1_CONST_BITMASKTSPTOUR",
            "DevProductivity_BitmaskTspTour",
            20,
            3,
            2.05,
            95.2,
            "BitmaskTspTourEdgeBoundary_hamiltonian_tour_Probe_052"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_053",
            "sos_dp_faultrecovery",
            "O_LOG_N_BITMASKTSPTOUR",
            "RealTimeAds_BitmaskTspTour",
            38,
            4,
            2.2,
            92.2,
            "BitmaskTspTourFaultRecovery_sos_dp_Probe_053"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_054",
            "broken_profile_shardrebalance",
            "O_N_LINEAR_BITMASKTSPTOUR",
            "DistributedKV_BitmaskTspTour",
            70,
            5,
            1.0,
            87.5,
            "BitmaskTspTourShardRebalance_broken_profile_Probe_054"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_055",
            "subset_transition_lockcontention",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "CloudInfra_BitmaskTspTour",
            108,
            1,
            1.15,
            82.8,
            "BitmaskTspTourLockContention_subset_transition_Probe_055"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_056",
            "bitmask_state_invariantaudit",
            "O_N_SQRT_N_BITMASKTSPTOUR",
            "HyperScaleDB_BitmaskTspTour",
            150,
            2,
            1.3,
            86.7,
            "BitmaskTspTourInvariantAudit_bitmask_state_Probe_056"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_057",
            "hamiltonian_tour_failoverdrill",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "DevProductivity_BitmaskTspTour",
            220,
            3,
            1.45,
            78.0,
            "BitmaskTspTourFailoverDrill_hamiltonian_tour_Probe_057"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_058",
            "sos_dp_productiontrace",
            "O_1_CONST_BITMASKTSPTOUR",
            "RealTimeAds_BitmaskTspTour",
            50,
            4,
            1.6,
            96.0,
            "BitmaskTspTourProductionTrace_sos_dp_Probe_058"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_059",
            "broken_profile_baseline",
            "O_LOG_N_BITMASKTSPTOUR",
            "DistributedKV_BitmaskTspTour",
            68,
            5,
            1.75,
            93.6,
            "BitmaskTspTourBaseline_broken_profile_Probe_059"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_060",
            "subset_transition_streamingload",
            "O_N_LINEAR_BITMASKTSPTOUR",
            "CloudInfra_BitmaskTspTour",
            100,
            1,
            1.9,
            88.9,
            "BitmaskTspTourStreamingLoad_subset_transition_Probe_060"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_061",
            "bitmask_state_scaleout",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "HyperScaleDB_BitmaskTspTour",
            138,
            2,
            2.05,
            84.2,
            "BitmaskTspTourScaleOut_bitmask_state_Probe_061"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_062",
            "hamiltonian_tour_latencybudget",
            "O_N_SQRT_N_BITMASKTSPTOUR",
            "DevProductivity_BitmaskTspTour",
            180,
            3,
            2.2,
            78.3,
            "BitmaskTspTourLatencyBudget_hamiltonian_tour_Probe_062"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_063",
            "sos_dp_memoryceiling",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "RealTimeAds_BitmaskTspTour",
            250,
            4,
            1.0,
            79.4,
            "BitmaskTspTourMemoryCeiling_sos_dp_Probe_063"
        ));
        return batch;
    }

    private static List<BitmaskTspTourScenarioSpec> loadPhaseFourEntries() {
        List<BitmaskTspTourScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_064",
            "broken_profile_scaleout",
            "O_LOG_N_BITMASKTSPTOUR",
            "AutonomousML_BitmaskTspTour",
            93,
            5,
            1.15,
            96.0,
            "BitmaskTspTourScaleOut_broken_profile_Probe_064"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_065",
            "subset_transition_latencybudget",
            "O_N_LINEAR_BITMASKTSPTOUR",
            "StreamIngest_BitmaskTspTour",
            125,
            1,
            1.3,
            91.7,
            "BitmaskTspTourLatencyBudget_subset_transition_Probe_065"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_066",
            "bitmask_state_memoryceiling",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "FinTechLedger_BitmaskTspTour",
            163,
            2,
            1.45,
            87.0,
            "BitmaskTspTourMemoryCeiling_bitmask_state_Probe_066"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_067",
            "hamiltonian_tour_regressioncheck",
            "O_N_SQRT_N_BITMASKTSPTOUR",
            "EdgeSecurity_BitmaskTspTour",
            205,
            3,
            1.6,
            81.1,
            "BitmaskTspTourRegressionCheck_hamiltonian_tour_Probe_067"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_068",
            "sos_dp_zerodowntime",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "CorePlatform_BitmaskTspTour",
            190,
            4,
            1.75,
            72.4,
            "BitmaskTspTourZeroDowntime_sos_dp_Probe_068"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_069",
            "broken_profile_staffreview",
            "O_1_CONST_BITMASKTSPTOUR",
            "AutonomousML_BitmaskTspTour",
            20,
            5,
            1.9,
            91.0,
            "BitmaskTspTourStaffReview_broken_profile_Probe_069"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_070",
            "subset_transition_edgeboundary",
            "O_LOG_N_BITMASKTSPTOUR",
            "StreamIngest_BitmaskTspTour",
            38,
            1,
            2.05,
            96.0,
            "BitmaskTspTourEdgeBoundary_subset_transition_Probe_070"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_071",
            "bitmask_state_faultrecovery",
            "O_N_LINEAR_BITMASKTSPTOUR",
            "FinTechLedger_BitmaskTspTour",
            70,
            2,
            2.2,
            93.1,
            "BitmaskTspTourFaultRecovery_bitmask_state_Probe_071"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_072",
            "hamiltonian_tour_shardrebalance",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "EdgeSecurity_BitmaskTspTour",
            108,
            3,
            1.0,
            88.4,
            "BitmaskTspTourShardRebalance_hamiltonian_tour_Probe_072"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_073",
            "sos_dp_lockcontention",
            "O_N_SQRT_N_BITMASKTSPTOUR",
            "CorePlatform_BitmaskTspTour",
            150,
            4,
            1.15,
            82.5,
            "BitmaskTspTourLockContention_sos_dp_Probe_073"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_074",
            "broken_profile_invariantaudit",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "AutonomousML_BitmaskTspTour",
            220,
            5,
            1.3,
            73.8,
            "BitmaskTspTourInvariantAudit_broken_profile_Probe_074"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_075",
            "subset_transition_failoverdrill",
            "O_1_CONST_BITMASKTSPTOUR",
            "StreamIngest_BitmaskTspTour",
            50,
            1,
            1.45,
            92.4,
            "BitmaskTspTourFailoverDrill_subset_transition_Probe_075"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_076",
            "bitmask_state_productiontrace",
            "O_LOG_N_BITMASKTSPTOUR",
            "FinTechLedger_BitmaskTspTour",
            68,
            2,
            1.6,
            89.4,
            "BitmaskTspTourProductionTrace_bitmask_state_Probe_076"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_077",
            "hamiltonian_tour_baseline",
            "O_N_LINEAR_BITMASKTSPTOUR",
            "EdgeSecurity_BitmaskTspTour",
            100,
            3,
            1.75,
            94.5,
            "BitmaskTspTourBaseline_hamiltonian_tour_Probe_077"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_078",
            "sos_dp_streamingload",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "CorePlatform_BitmaskTspTour",
            138,
            4,
            1.9,
            89.8,
            "BitmaskTspTourStreamingLoad_sos_dp_Probe_078"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_079",
            "broken_profile_scaleout",
            "O_N_SQRT_N_BITMASKTSPTOUR",
            "AutonomousML_BitmaskTspTour",
            180,
            5,
            2.05,
            83.9,
            "BitmaskTspTourScaleOut_broken_profile_Probe_079"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_080",
            "subset_transition_latencybudget",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "StreamIngest_BitmaskTspTour",
            250,
            1,
            2.2,
            75.2,
            "BitmaskTspTourLatencyBudget_subset_transition_Probe_080"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_081",
            "bitmask_state_memoryceiling",
            "O_1_CONST_BITMASKTSPTOUR",
            "FinTechLedger_BitmaskTspTour",
            80,
            2,
            1.0,
            93.8,
            "BitmaskTspTourMemoryCeiling_bitmask_state_Probe_081"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_082",
            "hamiltonian_tour_regressioncheck",
            "O_LOG_N_BITMASKTSPTOUR",
            "EdgeSecurity_BitmaskTspTour",
            98,
            3,
            1.15,
            90.8,
            "BitmaskTspTourRegressionCheck_hamiltonian_tour_Probe_082"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_083",
            "sos_dp_zerodowntime",
            "O_N_LINEAR_BITMASKTSPTOUR",
            "CorePlatform_BitmaskTspTour",
            130,
            4,
            1.3,
            86.1,
            "BitmaskTspTourZeroDowntime_sos_dp_Probe_083"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_084",
            "broken_profile_staffreview",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "AutonomousML_BitmaskTspTour",
            168,
            5,
            1.45,
            91.2,
            "BitmaskTspTourStaffReview_broken_profile_Probe_084"
        ));
        return batch;
    }

    private static List<BitmaskTspTourScenarioSpec> loadPhaseFiveEntries() {
        List<BitmaskTspTourScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_085",
            "subset_transition_regressioncheck",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "HyperScaleDB_BitmaskTspTour",
            190,
            1,
            1.6,
            78.0,
            "BitmaskTspTourRegressionCheck_subset_transition_Probe_085"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_086",
            "bitmask_state_zerodowntime",
            "O_1_CONST_BITMASKTSPTOUR",
            "DevProductivity_BitmaskTspTour",
            20,
            2,
            1.75,
            96.0,
            "BitmaskTspTourZeroDowntime_bitmask_state_Probe_086"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_087",
            "hamiltonian_tour_staffreview",
            "O_LOG_N_BITMASKTSPTOUR",
            "RealTimeAds_BitmaskTspTour",
            38,
            3,
            1.9,
            93.6,
            "BitmaskTspTourStaffReview_hamiltonian_tour_Probe_087"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_088",
            "sos_dp_edgeboundary",
            "O_N_LINEAR_BITMASKTSPTOUR",
            "DistributedKV_BitmaskTspTour",
            70,
            4,
            2.05,
            88.9,
            "BitmaskTspTourEdgeBoundary_sos_dp_Probe_088"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_089",
            "broken_profile_faultrecovery",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "CloudInfra_BitmaskTspTour",
            108,
            5,
            2.2,
            84.2,
            "BitmaskTspTourFaultRecovery_broken_profile_Probe_089"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_090",
            "subset_transition_shardrebalance",
            "O_N_SQRT_N_BITMASKTSPTOUR",
            "HyperScaleDB_BitmaskTspTour",
            150,
            1,
            1.0,
            78.3,
            "BitmaskTspTourShardRebalance_subset_transition_Probe_090"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_091",
            "bitmask_state_lockcontention",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "DevProductivity_BitmaskTspTour",
            220,
            2,
            1.15,
            79.4,
            "BitmaskTspTourLockContention_bitmask_state_Probe_091"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_092",
            "hamiltonian_tour_invariantaudit",
            "O_1_CONST_BITMASKTSPTOUR",
            "RealTimeAds_BitmaskTspTour",
            50,
            3,
            1.3,
            96.0,
            "BitmaskTspTourInvariantAudit_hamiltonian_tour_Probe_092"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_093",
            "sos_dp_failoverdrill",
            "O_LOG_N_BITMASKTSPTOUR",
            "DistributedKV_BitmaskTspTour",
            68,
            4,
            1.45,
            95.0,
            "BitmaskTspTourFailoverDrill_sos_dp_Probe_093"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_094",
            "broken_profile_productiontrace",
            "O_N_LINEAR_BITMASKTSPTOUR",
            "CloudInfra_BitmaskTspTour",
            100,
            5,
            1.6,
            90.3,
            "BitmaskTspTourProductionTrace_broken_profile_Probe_094"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_095",
            "subset_transition_baseline",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "HyperScaleDB_BitmaskTspTour",
            138,
            1,
            1.75,
            85.6,
            "BitmaskTspTourBaseline_subset_transition_Probe_095"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_096",
            "bitmask_state_streamingload",
            "O_N_SQRT_N_BITMASKTSPTOUR",
            "DevProductivity_BitmaskTspTour",
            180,
            2,
            1.9,
            79.7,
            "BitmaskTspTourStreamingLoad_bitmask_state_Probe_096"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_097",
            "hamiltonian_tour_scaleout",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "RealTimeAds_BitmaskTspTour",
            250,
            3,
            2.05,
            71.0,
            "BitmaskTspTourScaleOut_hamiltonian_tour_Probe_097"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_098",
            "sos_dp_latencybudget",
            "O_1_CONST_BITMASKTSPTOUR",
            "DistributedKV_BitmaskTspTour",
            80,
            4,
            2.2,
            96.0,
            "BitmaskTspTourLatencyBudget_sos_dp_Probe_098"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_099",
            "broken_profile_memoryceiling",
            "O_LOG_N_BITMASKTSPTOUR",
            "CloudInfra_BitmaskTspTour",
            98,
            5,
            1.0,
            96.0,
            "BitmaskTspTourMemoryCeiling_broken_profile_Probe_099"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_100",
            "subset_transition_regressioncheck",
            "O_N_LINEAR_BITMASKTSPTOUR",
            "HyperScaleDB_BitmaskTspTour",
            130,
            1,
            1.15,
            91.7,
            "BitmaskTspTourRegressionCheck_subset_transition_Probe_100"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_bitmask_state_101",
            "bitmask_state_zerodowntime",
            "O_N_LOG_N_BITMASKTSPTOUR",
            "DevProductivity_BitmaskTspTour",
            168,
            2,
            1.3,
            87.0,
            "BitmaskTspTourZeroDowntime_bitmask_state_Probe_101"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_hamiltonian_tour_102",
            "hamiltonian_tour_staffreview",
            "O_N_SQRT_N_BITMASKTSPTOUR",
            "RealTimeAds_BitmaskTspTour",
            125,
            3,
            1.45,
            81.1,
            "BitmaskTspTourStaffReview_hamiltonian_tour_Probe_102"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_sos_dp_103",
            "sos_dp_edgeboundary",
            "O_N_2_QUAD_BITMASKTSPTOUR",
            "DistributedKV_BitmaskTspTour",
            195,
            4,
            1.6,
            72.4,
            "BitmaskTspTourEdgeBoundary_sos_dp_Probe_103"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_broken_profile_104",
            "broken_profile_faultrecovery",
            "O_1_CONST_BITMASKTSPTOUR",
            "CloudInfra_BitmaskTspTour",
            25,
            5,
            1.75,
            91.0,
            "BitmaskTspTourFaultRecovery_broken_profile_Probe_104"
        ));
        batch.add(new BitmaskTspTourScenarioSpec(
            "bitmask_tsp_tour_subset_transition_105",
            "subset_transition_shardrebalance",
            "O_LOG_N_BITMASKTSPTOUR",
            "HyperScaleDB_BitmaskTspTour",
            43,
            1,
            1.9,
            96.0,
            "BitmaskTspTourShardRebalance_subset_transition_Probe_105"
        ));
        return batch;
    }

    public double computeBitmaskTspTourBitmaskStateMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BitmaskTspTour.bitmask_state");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBitmaskTspTourHamiltonianTourMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BitmaskTspTour.hamiltonian_tour");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBitmaskTspTourSosDpMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BitmaskTspTour.sos_dp");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBitmaskTspTourBrokenProfileMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BitmaskTspTour.broken_profile");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeBitmaskTspTourSubsetTransitionMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for BitmaskTspTour.subset_transition");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
