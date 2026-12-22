package com.skillforge.curriculum.jvmtuning;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ZgcG1PauseProfileCurriculumModule {

    public record ZgcG1PauseProfileScenarioSpec(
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

    public record ZgcG1PauseProfileEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<ZgcG1PauseProfileScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, ZgcG1PauseProfileScenarioSpec> registryIndex = new LinkedHashMap<>();

    public ZgcG1PauseProfileCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<ZgcG1PauseProfileScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public ZgcG1PauseProfileEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<ZgcG1PauseProfileScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new ZgcG1PauseProfileEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<ZgcG1PauseProfileScenarioSpec> loadPhaseOneEntries() {
        List<ZgcG1PauseProfileScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_001",
            "humongous_region_edgeboundary",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "CloudInfra_ZgcG1PauseProfile",
            33,
            2,
            1.15,
            96.0,
            "ZgcG1PauseProfileEdgeBoundary_humongous_region_Probe_001"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_002",
            "mixed_evacuation_faultrecovery",
            "O_N_LINEAR_ZGCG1PAUSEPROFILE",
            "HyperScaleDB_ZgcG1PauseProfile",
            65,
            3,
            1.3,
            91.7,
            "ZgcG1PauseProfileFaultRecovery_mixed_evacuation_Probe_002"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_003",
            "colored_pointer_shardrebalance",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "DevProductivity_ZgcG1PauseProfile",
            103,
            4,
            1.45,
            87.0,
            "ZgcG1PauseProfileShardRebalance_colored_pointer_Probe_003"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_004",
            "allocation_stall_lockcontention",
            "O_N_SQRT_N_ZGCG1PAUSEPROFILE",
            "RealTimeAds_ZgcG1PauseProfile",
            145,
            5,
            1.6,
            81.1,
            "ZgcG1PauseProfileLockContention_allocation_stall_Probe_004"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_005",
            "metaspace_leak_invariantaudit",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "DistributedKV_ZgcG1PauseProfile",
            215,
            1,
            1.75,
            72.4,
            "ZgcG1PauseProfileInvariantAudit_metaspace_leak_Probe_005"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_006",
            "humongous_region_failoverdrill",
            "O_1_CONST_ZGCG1PAUSEPROFILE",
            "CloudInfra_ZgcG1PauseProfile",
            45,
            2,
            1.9,
            91.0,
            "ZgcG1PauseProfileFailoverDrill_humongous_region_Probe_006"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_007",
            "mixed_evacuation_productiontrace",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "HyperScaleDB_ZgcG1PauseProfile",
            63,
            3,
            2.05,
            96.0,
            "ZgcG1PauseProfileProductionTrace_mixed_evacuation_Probe_007"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_008",
            "colored_pointer_baseline",
            "O_N_LINEAR_ZGCG1PAUSEPROFILE",
            "DevProductivity_ZgcG1PauseProfile",
            95,
            4,
            2.2,
            93.1,
            "ZgcG1PauseProfileBaseline_colored_pointer_Probe_008"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_009",
            "allocation_stall_streamingload",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "RealTimeAds_ZgcG1PauseProfile",
            133,
            5,
            1.0,
            88.4,
            "ZgcG1PauseProfileStreamingLoad_allocation_stall_Probe_009"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_010",
            "metaspace_leak_scaleout",
            "O_N_SQRT_N_ZGCG1PAUSEPROFILE",
            "DistributedKV_ZgcG1PauseProfile",
            175,
            1,
            1.15,
            82.5,
            "ZgcG1PauseProfileScaleOut_metaspace_leak_Probe_010"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_011",
            "humongous_region_latencybudget",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "CloudInfra_ZgcG1PauseProfile",
            245,
            2,
            1.3,
            73.8,
            "ZgcG1PauseProfileLatencyBudget_humongous_region_Probe_011"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_012",
            "mixed_evacuation_memoryceiling",
            "O_1_CONST_ZGCG1PAUSEPROFILE",
            "HyperScaleDB_ZgcG1PauseProfile",
            75,
            3,
            1.45,
            92.4,
            "ZgcG1PauseProfileMemoryCeiling_mixed_evacuation_Probe_012"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_013",
            "colored_pointer_regressioncheck",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "DevProductivity_ZgcG1PauseProfile",
            93,
            4,
            1.6,
            89.4,
            "ZgcG1PauseProfileRegressionCheck_colored_pointer_Probe_013"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_014",
            "allocation_stall_zerodowntime",
            "O_N_LINEAR_ZGCG1PAUSEPROFILE",
            "RealTimeAds_ZgcG1PauseProfile",
            125,
            5,
            1.75,
            94.5,
            "ZgcG1PauseProfileZeroDowntime_allocation_stall_Probe_014"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_015",
            "metaspace_leak_staffreview",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "DistributedKV_ZgcG1PauseProfile",
            163,
            1,
            1.9,
            89.8,
            "ZgcG1PauseProfileStaffReview_metaspace_leak_Probe_015"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_016",
            "humongous_region_edgeboundary",
            "O_N_SQRT_N_ZGCG1PAUSEPROFILE",
            "CloudInfra_ZgcG1PauseProfile",
            205,
            2,
            2.05,
            83.9,
            "ZgcG1PauseProfileEdgeBoundary_humongous_region_Probe_016"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_017",
            "mixed_evacuation_faultrecovery",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "HyperScaleDB_ZgcG1PauseProfile",
            190,
            3,
            2.2,
            75.2,
            "ZgcG1PauseProfileFaultRecovery_mixed_evacuation_Probe_017"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_018",
            "colored_pointer_shardrebalance",
            "O_1_CONST_ZGCG1PAUSEPROFILE",
            "DevProductivity_ZgcG1PauseProfile",
            20,
            4,
            1.0,
            93.8,
            "ZgcG1PauseProfileShardRebalance_colored_pointer_Probe_018"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_019",
            "allocation_stall_lockcontention",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "RealTimeAds_ZgcG1PauseProfile",
            38,
            5,
            1.15,
            90.8,
            "ZgcG1PauseProfileLockContention_allocation_stall_Probe_019"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_020",
            "metaspace_leak_invariantaudit",
            "O_N_LINEAR_ZGCG1PAUSEPROFILE",
            "DistributedKV_ZgcG1PauseProfile",
            70,
            1,
            1.3,
            86.1,
            "ZgcG1PauseProfileInvariantAudit_metaspace_leak_Probe_020"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_021",
            "humongous_region_failoverdrill",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "CloudInfra_ZgcG1PauseProfile",
            108,
            2,
            1.45,
            91.2,
            "ZgcG1PauseProfileFailoverDrill_humongous_region_Probe_021"
        ));
        return batch;
    }

    private static List<ZgcG1PauseProfileScenarioSpec> loadPhaseTwoEntries() {
        List<ZgcG1PauseProfileScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_022",
            "mixed_evacuation_lockcontention",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "FinTechLedger_ZgcG1PauseProfile",
            215,
            3,
            1.6,
            78.0,
            "ZgcG1PauseProfileLockContention_mixed_evacuation_Probe_022"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_023",
            "colored_pointer_invariantaudit",
            "O_1_CONST_ZGCG1PAUSEPROFILE",
            "EdgeSecurity_ZgcG1PauseProfile",
            45,
            4,
            1.75,
            96.0,
            "ZgcG1PauseProfileInvariantAudit_colored_pointer_Probe_023"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_024",
            "allocation_stall_failoverdrill",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "CorePlatform_ZgcG1PauseProfile",
            63,
            5,
            1.9,
            93.6,
            "ZgcG1PauseProfileFailoverDrill_allocation_stall_Probe_024"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_025",
            "metaspace_leak_productiontrace",
            "O_N_LINEAR_ZGCG1PAUSEPROFILE",
            "AutonomousML_ZgcG1PauseProfile",
            95,
            1,
            2.05,
            88.9,
            "ZgcG1PauseProfileProductionTrace_metaspace_leak_Probe_025"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_026",
            "humongous_region_baseline",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "StreamIngest_ZgcG1PauseProfile",
            133,
            2,
            2.2,
            84.2,
            "ZgcG1PauseProfileBaseline_humongous_region_Probe_026"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_027",
            "mixed_evacuation_streamingload",
            "O_N_SQRT_N_ZGCG1PAUSEPROFILE",
            "FinTechLedger_ZgcG1PauseProfile",
            175,
            3,
            1.0,
            78.3,
            "ZgcG1PauseProfileStreamingLoad_mixed_evacuation_Probe_027"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_028",
            "colored_pointer_scaleout",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "EdgeSecurity_ZgcG1PauseProfile",
            245,
            4,
            1.15,
            79.4,
            "ZgcG1PauseProfileScaleOut_colored_pointer_Probe_028"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_029",
            "allocation_stall_latencybudget",
            "O_1_CONST_ZGCG1PAUSEPROFILE",
            "CorePlatform_ZgcG1PauseProfile",
            75,
            5,
            1.3,
            96.0,
            "ZgcG1PauseProfileLatencyBudget_allocation_stall_Probe_029"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_030",
            "metaspace_leak_memoryceiling",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "AutonomousML_ZgcG1PauseProfile",
            93,
            1,
            1.45,
            95.0,
            "ZgcG1PauseProfileMemoryCeiling_metaspace_leak_Probe_030"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_031",
            "humongous_region_regressioncheck",
            "O_N_LINEAR_ZGCG1PAUSEPROFILE",
            "StreamIngest_ZgcG1PauseProfile",
            125,
            2,
            1.6,
            90.3,
            "ZgcG1PauseProfileRegressionCheck_humongous_region_Probe_031"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_032",
            "mixed_evacuation_zerodowntime",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "FinTechLedger_ZgcG1PauseProfile",
            163,
            3,
            1.75,
            85.6,
            "ZgcG1PauseProfileZeroDowntime_mixed_evacuation_Probe_032"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_033",
            "colored_pointer_staffreview",
            "O_N_SQRT_N_ZGCG1PAUSEPROFILE",
            "EdgeSecurity_ZgcG1PauseProfile",
            205,
            4,
            1.9,
            79.7,
            "ZgcG1PauseProfileStaffReview_colored_pointer_Probe_033"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_034",
            "allocation_stall_edgeboundary",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "CorePlatform_ZgcG1PauseProfile",
            190,
            5,
            2.05,
            71.0,
            "ZgcG1PauseProfileEdgeBoundary_allocation_stall_Probe_034"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_035",
            "metaspace_leak_faultrecovery",
            "O_1_CONST_ZGCG1PAUSEPROFILE",
            "AutonomousML_ZgcG1PauseProfile",
            20,
            1,
            2.2,
            96.0,
            "ZgcG1PauseProfileFaultRecovery_metaspace_leak_Probe_035"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_036",
            "humongous_region_shardrebalance",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "StreamIngest_ZgcG1PauseProfile",
            38,
            2,
            1.0,
            96.0,
            "ZgcG1PauseProfileShardRebalance_humongous_region_Probe_036"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_037",
            "mixed_evacuation_lockcontention",
            "O_N_LINEAR_ZGCG1PAUSEPROFILE",
            "FinTechLedger_ZgcG1PauseProfile",
            70,
            3,
            1.15,
            91.7,
            "ZgcG1PauseProfileLockContention_mixed_evacuation_Probe_037"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_038",
            "colored_pointer_invariantaudit",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "EdgeSecurity_ZgcG1PauseProfile",
            108,
            4,
            1.3,
            87.0,
            "ZgcG1PauseProfileInvariantAudit_colored_pointer_Probe_038"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_039",
            "allocation_stall_failoverdrill",
            "O_N_SQRT_N_ZGCG1PAUSEPROFILE",
            "CorePlatform_ZgcG1PauseProfile",
            150,
            5,
            1.45,
            81.1,
            "ZgcG1PauseProfileFailoverDrill_allocation_stall_Probe_039"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_040",
            "metaspace_leak_productiontrace",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "AutonomousML_ZgcG1PauseProfile",
            220,
            1,
            1.6,
            72.4,
            "ZgcG1PauseProfileProductionTrace_metaspace_leak_Probe_040"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_041",
            "humongous_region_baseline",
            "O_1_CONST_ZGCG1PAUSEPROFILE",
            "StreamIngest_ZgcG1PauseProfile",
            50,
            2,
            1.75,
            91.0,
            "ZgcG1PauseProfileBaseline_humongous_region_Probe_041"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_042",
            "mixed_evacuation_streamingload",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "FinTechLedger_ZgcG1PauseProfile",
            68,
            3,
            1.9,
            96.0,
            "ZgcG1PauseProfileStreamingLoad_mixed_evacuation_Probe_042"
        ));
        return batch;
    }

    private static List<ZgcG1PauseProfileScenarioSpec> loadPhaseThreeEntries() {
        List<ZgcG1PauseProfileScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_043",
            "colored_pointer_productiontrace",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "RealTimeAds_ZgcG1PauseProfile",
            133,
            4,
            2.05,
            89.8,
            "ZgcG1PauseProfileProductionTrace_colored_pointer_Probe_043"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_044",
            "allocation_stall_baseline",
            "O_N_SQRT_N_ZGCG1PAUSEPROFILE",
            "DistributedKV_ZgcG1PauseProfile",
            175,
            5,
            2.2,
            83.9,
            "ZgcG1PauseProfileBaseline_allocation_stall_Probe_044"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_045",
            "metaspace_leak_streamingload",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "CloudInfra_ZgcG1PauseProfile",
            245,
            1,
            1.0,
            75.2,
            "ZgcG1PauseProfileStreamingLoad_metaspace_leak_Probe_045"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_046",
            "humongous_region_scaleout",
            "O_1_CONST_ZGCG1PAUSEPROFILE",
            "HyperScaleDB_ZgcG1PauseProfile",
            75,
            2,
            1.15,
            93.8,
            "ZgcG1PauseProfileScaleOut_humongous_region_Probe_046"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_047",
            "mixed_evacuation_latencybudget",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "DevProductivity_ZgcG1PauseProfile",
            93,
            3,
            1.3,
            90.8,
            "ZgcG1PauseProfileLatencyBudget_mixed_evacuation_Probe_047"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_048",
            "colored_pointer_memoryceiling",
            "O_N_LINEAR_ZGCG1PAUSEPROFILE",
            "RealTimeAds_ZgcG1PauseProfile",
            125,
            4,
            1.45,
            86.1,
            "ZgcG1PauseProfileMemoryCeiling_colored_pointer_Probe_048"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_049",
            "allocation_stall_regressioncheck",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "DistributedKV_ZgcG1PauseProfile",
            163,
            5,
            1.6,
            91.2,
            "ZgcG1PauseProfileRegressionCheck_allocation_stall_Probe_049"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_050",
            "metaspace_leak_zerodowntime",
            "O_N_SQRT_N_ZGCG1PAUSEPROFILE",
            "CloudInfra_ZgcG1PauseProfile",
            205,
            1,
            1.75,
            85.3,
            "ZgcG1PauseProfileZeroDowntime_metaspace_leak_Probe_050"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_051",
            "humongous_region_staffreview",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "HyperScaleDB_ZgcG1PauseProfile",
            190,
            2,
            1.9,
            76.6,
            "ZgcG1PauseProfileStaffReview_humongous_region_Probe_051"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_052",
            "mixed_evacuation_edgeboundary",
            "O_1_CONST_ZGCG1PAUSEPROFILE",
            "DevProductivity_ZgcG1PauseProfile",
            20,
            3,
            2.05,
            95.2,
            "ZgcG1PauseProfileEdgeBoundary_mixed_evacuation_Probe_052"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_053",
            "colored_pointer_faultrecovery",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "RealTimeAds_ZgcG1PauseProfile",
            38,
            4,
            2.2,
            92.2,
            "ZgcG1PauseProfileFaultRecovery_colored_pointer_Probe_053"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_054",
            "allocation_stall_shardrebalance",
            "O_N_LINEAR_ZGCG1PAUSEPROFILE",
            "DistributedKV_ZgcG1PauseProfile",
            70,
            5,
            1.0,
            87.5,
            "ZgcG1PauseProfileShardRebalance_allocation_stall_Probe_054"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_055",
            "metaspace_leak_lockcontention",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "CloudInfra_ZgcG1PauseProfile",
            108,
            1,
            1.15,
            82.8,
            "ZgcG1PauseProfileLockContention_metaspace_leak_Probe_055"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_056",
            "humongous_region_invariantaudit",
            "O_N_SQRT_N_ZGCG1PAUSEPROFILE",
            "HyperScaleDB_ZgcG1PauseProfile",
            150,
            2,
            1.3,
            86.7,
            "ZgcG1PauseProfileInvariantAudit_humongous_region_Probe_056"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_057",
            "mixed_evacuation_failoverdrill",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "DevProductivity_ZgcG1PauseProfile",
            220,
            3,
            1.45,
            78.0,
            "ZgcG1PauseProfileFailoverDrill_mixed_evacuation_Probe_057"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_058",
            "colored_pointer_productiontrace",
            "O_1_CONST_ZGCG1PAUSEPROFILE",
            "RealTimeAds_ZgcG1PauseProfile",
            50,
            4,
            1.6,
            96.0,
            "ZgcG1PauseProfileProductionTrace_colored_pointer_Probe_058"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_059",
            "allocation_stall_baseline",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "DistributedKV_ZgcG1PauseProfile",
            68,
            5,
            1.75,
            93.6,
            "ZgcG1PauseProfileBaseline_allocation_stall_Probe_059"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_060",
            "metaspace_leak_streamingload",
            "O_N_LINEAR_ZGCG1PAUSEPROFILE",
            "CloudInfra_ZgcG1PauseProfile",
            100,
            1,
            1.9,
            88.9,
            "ZgcG1PauseProfileStreamingLoad_metaspace_leak_Probe_060"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_061",
            "humongous_region_scaleout",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "HyperScaleDB_ZgcG1PauseProfile",
            138,
            2,
            2.05,
            84.2,
            "ZgcG1PauseProfileScaleOut_humongous_region_Probe_061"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_062",
            "mixed_evacuation_latencybudget",
            "O_N_SQRT_N_ZGCG1PAUSEPROFILE",
            "DevProductivity_ZgcG1PauseProfile",
            180,
            3,
            2.2,
            78.3,
            "ZgcG1PauseProfileLatencyBudget_mixed_evacuation_Probe_062"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_063",
            "colored_pointer_memoryceiling",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "RealTimeAds_ZgcG1PauseProfile",
            250,
            4,
            1.0,
            79.4,
            "ZgcG1PauseProfileMemoryCeiling_colored_pointer_Probe_063"
        ));
        return batch;
    }

    private static List<ZgcG1PauseProfileScenarioSpec> loadPhaseFourEntries() {
        List<ZgcG1PauseProfileScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_064",
            "allocation_stall_scaleout",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "AutonomousML_ZgcG1PauseProfile",
            93,
            5,
            1.15,
            96.0,
            "ZgcG1PauseProfileScaleOut_allocation_stall_Probe_064"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_065",
            "metaspace_leak_latencybudget",
            "O_N_LINEAR_ZGCG1PAUSEPROFILE",
            "StreamIngest_ZgcG1PauseProfile",
            125,
            1,
            1.3,
            91.7,
            "ZgcG1PauseProfileLatencyBudget_metaspace_leak_Probe_065"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_066",
            "humongous_region_memoryceiling",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "FinTechLedger_ZgcG1PauseProfile",
            163,
            2,
            1.45,
            87.0,
            "ZgcG1PauseProfileMemoryCeiling_humongous_region_Probe_066"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_067",
            "mixed_evacuation_regressioncheck",
            "O_N_SQRT_N_ZGCG1PAUSEPROFILE",
            "EdgeSecurity_ZgcG1PauseProfile",
            205,
            3,
            1.6,
            81.1,
            "ZgcG1PauseProfileRegressionCheck_mixed_evacuation_Probe_067"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_068",
            "colored_pointer_zerodowntime",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "CorePlatform_ZgcG1PauseProfile",
            190,
            4,
            1.75,
            72.4,
            "ZgcG1PauseProfileZeroDowntime_colored_pointer_Probe_068"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_069",
            "allocation_stall_staffreview",
            "O_1_CONST_ZGCG1PAUSEPROFILE",
            "AutonomousML_ZgcG1PauseProfile",
            20,
            5,
            1.9,
            91.0,
            "ZgcG1PauseProfileStaffReview_allocation_stall_Probe_069"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_070",
            "metaspace_leak_edgeboundary",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "StreamIngest_ZgcG1PauseProfile",
            38,
            1,
            2.05,
            96.0,
            "ZgcG1PauseProfileEdgeBoundary_metaspace_leak_Probe_070"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_071",
            "humongous_region_faultrecovery",
            "O_N_LINEAR_ZGCG1PAUSEPROFILE",
            "FinTechLedger_ZgcG1PauseProfile",
            70,
            2,
            2.2,
            93.1,
            "ZgcG1PauseProfileFaultRecovery_humongous_region_Probe_071"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_072",
            "mixed_evacuation_shardrebalance",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "EdgeSecurity_ZgcG1PauseProfile",
            108,
            3,
            1.0,
            88.4,
            "ZgcG1PauseProfileShardRebalance_mixed_evacuation_Probe_072"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_073",
            "colored_pointer_lockcontention",
            "O_N_SQRT_N_ZGCG1PAUSEPROFILE",
            "CorePlatform_ZgcG1PauseProfile",
            150,
            4,
            1.15,
            82.5,
            "ZgcG1PauseProfileLockContention_colored_pointer_Probe_073"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_074",
            "allocation_stall_invariantaudit",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "AutonomousML_ZgcG1PauseProfile",
            220,
            5,
            1.3,
            73.8,
            "ZgcG1PauseProfileInvariantAudit_allocation_stall_Probe_074"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_075",
            "metaspace_leak_failoverdrill",
            "O_1_CONST_ZGCG1PAUSEPROFILE",
            "StreamIngest_ZgcG1PauseProfile",
            50,
            1,
            1.45,
            92.4,
            "ZgcG1PauseProfileFailoverDrill_metaspace_leak_Probe_075"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_076",
            "humongous_region_productiontrace",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "FinTechLedger_ZgcG1PauseProfile",
            68,
            2,
            1.6,
            89.4,
            "ZgcG1PauseProfileProductionTrace_humongous_region_Probe_076"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_077",
            "mixed_evacuation_baseline",
            "O_N_LINEAR_ZGCG1PAUSEPROFILE",
            "EdgeSecurity_ZgcG1PauseProfile",
            100,
            3,
            1.75,
            94.5,
            "ZgcG1PauseProfileBaseline_mixed_evacuation_Probe_077"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_078",
            "colored_pointer_streamingload",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "CorePlatform_ZgcG1PauseProfile",
            138,
            4,
            1.9,
            89.8,
            "ZgcG1PauseProfileStreamingLoad_colored_pointer_Probe_078"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_079",
            "allocation_stall_scaleout",
            "O_N_SQRT_N_ZGCG1PAUSEPROFILE",
            "AutonomousML_ZgcG1PauseProfile",
            180,
            5,
            2.05,
            83.9,
            "ZgcG1PauseProfileScaleOut_allocation_stall_Probe_079"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_080",
            "metaspace_leak_latencybudget",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "StreamIngest_ZgcG1PauseProfile",
            250,
            1,
            2.2,
            75.2,
            "ZgcG1PauseProfileLatencyBudget_metaspace_leak_Probe_080"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_081",
            "humongous_region_memoryceiling",
            "O_1_CONST_ZGCG1PAUSEPROFILE",
            "FinTechLedger_ZgcG1PauseProfile",
            80,
            2,
            1.0,
            93.8,
            "ZgcG1PauseProfileMemoryCeiling_humongous_region_Probe_081"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_082",
            "mixed_evacuation_regressioncheck",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "EdgeSecurity_ZgcG1PauseProfile",
            98,
            3,
            1.15,
            90.8,
            "ZgcG1PauseProfileRegressionCheck_mixed_evacuation_Probe_082"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_083",
            "colored_pointer_zerodowntime",
            "O_N_LINEAR_ZGCG1PAUSEPROFILE",
            "CorePlatform_ZgcG1PauseProfile",
            130,
            4,
            1.3,
            86.1,
            "ZgcG1PauseProfileZeroDowntime_colored_pointer_Probe_083"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_084",
            "allocation_stall_staffreview",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "AutonomousML_ZgcG1PauseProfile",
            168,
            5,
            1.45,
            91.2,
            "ZgcG1PauseProfileStaffReview_allocation_stall_Probe_084"
        ));
        return batch;
    }

    private static List<ZgcG1PauseProfileScenarioSpec> loadPhaseFiveEntries() {
        List<ZgcG1PauseProfileScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_085",
            "metaspace_leak_regressioncheck",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "HyperScaleDB_ZgcG1PauseProfile",
            190,
            1,
            1.6,
            78.0,
            "ZgcG1PauseProfileRegressionCheck_metaspace_leak_Probe_085"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_086",
            "humongous_region_zerodowntime",
            "O_1_CONST_ZGCG1PAUSEPROFILE",
            "DevProductivity_ZgcG1PauseProfile",
            20,
            2,
            1.75,
            96.0,
            "ZgcG1PauseProfileZeroDowntime_humongous_region_Probe_086"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_087",
            "mixed_evacuation_staffreview",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "RealTimeAds_ZgcG1PauseProfile",
            38,
            3,
            1.9,
            93.6,
            "ZgcG1PauseProfileStaffReview_mixed_evacuation_Probe_087"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_088",
            "colored_pointer_edgeboundary",
            "O_N_LINEAR_ZGCG1PAUSEPROFILE",
            "DistributedKV_ZgcG1PauseProfile",
            70,
            4,
            2.05,
            88.9,
            "ZgcG1PauseProfileEdgeBoundary_colored_pointer_Probe_088"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_089",
            "allocation_stall_faultrecovery",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "CloudInfra_ZgcG1PauseProfile",
            108,
            5,
            2.2,
            84.2,
            "ZgcG1PauseProfileFaultRecovery_allocation_stall_Probe_089"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_090",
            "metaspace_leak_shardrebalance",
            "O_N_SQRT_N_ZGCG1PAUSEPROFILE",
            "HyperScaleDB_ZgcG1PauseProfile",
            150,
            1,
            1.0,
            78.3,
            "ZgcG1PauseProfileShardRebalance_metaspace_leak_Probe_090"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_091",
            "humongous_region_lockcontention",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "DevProductivity_ZgcG1PauseProfile",
            220,
            2,
            1.15,
            79.4,
            "ZgcG1PauseProfileLockContention_humongous_region_Probe_091"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_092",
            "mixed_evacuation_invariantaudit",
            "O_1_CONST_ZGCG1PAUSEPROFILE",
            "RealTimeAds_ZgcG1PauseProfile",
            50,
            3,
            1.3,
            96.0,
            "ZgcG1PauseProfileInvariantAudit_mixed_evacuation_Probe_092"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_093",
            "colored_pointer_failoverdrill",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "DistributedKV_ZgcG1PauseProfile",
            68,
            4,
            1.45,
            95.0,
            "ZgcG1PauseProfileFailoverDrill_colored_pointer_Probe_093"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_094",
            "allocation_stall_productiontrace",
            "O_N_LINEAR_ZGCG1PAUSEPROFILE",
            "CloudInfra_ZgcG1PauseProfile",
            100,
            5,
            1.6,
            90.3,
            "ZgcG1PauseProfileProductionTrace_allocation_stall_Probe_094"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_095",
            "metaspace_leak_baseline",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "HyperScaleDB_ZgcG1PauseProfile",
            138,
            1,
            1.75,
            85.6,
            "ZgcG1PauseProfileBaseline_metaspace_leak_Probe_095"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_096",
            "humongous_region_streamingload",
            "O_N_SQRT_N_ZGCG1PAUSEPROFILE",
            "DevProductivity_ZgcG1PauseProfile",
            180,
            2,
            1.9,
            79.7,
            "ZgcG1PauseProfileStreamingLoad_humongous_region_Probe_096"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_097",
            "mixed_evacuation_scaleout",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "RealTimeAds_ZgcG1PauseProfile",
            250,
            3,
            2.05,
            71.0,
            "ZgcG1PauseProfileScaleOut_mixed_evacuation_Probe_097"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_098",
            "colored_pointer_latencybudget",
            "O_1_CONST_ZGCG1PAUSEPROFILE",
            "DistributedKV_ZgcG1PauseProfile",
            80,
            4,
            2.2,
            96.0,
            "ZgcG1PauseProfileLatencyBudget_colored_pointer_Probe_098"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_099",
            "allocation_stall_memoryceiling",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "CloudInfra_ZgcG1PauseProfile",
            98,
            5,
            1.0,
            96.0,
            "ZgcG1PauseProfileMemoryCeiling_allocation_stall_Probe_099"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_100",
            "metaspace_leak_regressioncheck",
            "O_N_LINEAR_ZGCG1PAUSEPROFILE",
            "HyperScaleDB_ZgcG1PauseProfile",
            130,
            1,
            1.15,
            91.7,
            "ZgcG1PauseProfileRegressionCheck_metaspace_leak_Probe_100"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_humongous_region_101",
            "humongous_region_zerodowntime",
            "O_N_LOG_N_ZGCG1PAUSEPROFILE",
            "DevProductivity_ZgcG1PauseProfile",
            168,
            2,
            1.3,
            87.0,
            "ZgcG1PauseProfileZeroDowntime_humongous_region_Probe_101"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_mixed_evacuation_102",
            "mixed_evacuation_staffreview",
            "O_N_SQRT_N_ZGCG1PAUSEPROFILE",
            "RealTimeAds_ZgcG1PauseProfile",
            125,
            3,
            1.45,
            81.1,
            "ZgcG1PauseProfileStaffReview_mixed_evacuation_Probe_102"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_colored_pointer_103",
            "colored_pointer_edgeboundary",
            "O_N_2_QUAD_ZGCG1PAUSEPROFILE",
            "DistributedKV_ZgcG1PauseProfile",
            195,
            4,
            1.6,
            72.4,
            "ZgcG1PauseProfileEdgeBoundary_colored_pointer_Probe_103"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_allocation_stall_104",
            "allocation_stall_faultrecovery",
            "O_1_CONST_ZGCG1PAUSEPROFILE",
            "CloudInfra_ZgcG1PauseProfile",
            25,
            5,
            1.75,
            91.0,
            "ZgcG1PauseProfileFaultRecovery_allocation_stall_Probe_104"
        ));
        batch.add(new ZgcG1PauseProfileScenarioSpec(
            "zgc_g1_pause_profile_metaspace_leak_105",
            "metaspace_leak_shardrebalance",
            "O_LOG_N_ZGCG1PAUSEPROFILE",
            "HyperScaleDB_ZgcG1PauseProfile",
            43,
            1,
            1.9,
            96.0,
            "ZgcG1PauseProfileShardRebalance_metaspace_leak_Probe_105"
        ));
        return batch;
    }

    public double computeZgcG1PauseProfileHumongousRegionMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ZgcG1PauseProfile.humongous_region");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeZgcG1PauseProfileMixedEvacuationMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ZgcG1PauseProfile.mixed_evacuation");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeZgcG1PauseProfileColoredPointerMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ZgcG1PauseProfile.colored_pointer");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeZgcG1PauseProfileAllocationStallMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ZgcG1PauseProfile.allocation_stall");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeZgcG1PauseProfileMetaspaceLeakMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ZgcG1PauseProfile.metaspace_leak");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
