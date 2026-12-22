package com.skillforge.curriculum.behavioralrubrics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class MockDebriefCoachingCurriculumModule {

    public record MockDebriefCoachingScenarioSpec(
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

    public record MockDebriefCoachingEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<MockDebriefCoachingScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, MockDebriefCoachingScenarioSpec> registryIndex = new LinkedHashMap<>();

    public MockDebriefCoachingCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<MockDebriefCoachingScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public MockDebriefCoachingEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<MockDebriefCoachingScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new MockDebriefCoachingEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<MockDebriefCoachingScenarioSpec> loadPhaseOneEntries() {
        List<MockDebriefCoachingScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_001",
            "filler_word_cadence_edgeboundary",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "CloudInfra_MockDebriefCoaching",
            33,
            2,
            1.15,
            96.0,
            "MockDebriefCoachingEdgeBoundary_filler_word_cadence_Probe_001"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_002",
            "rambling_time_cap_faultrecovery",
            "O_N_LINEAR_MOCKDEBRIEFCOACHING",
            "HyperScaleDB_MockDebriefCoaching",
            65,
            3,
            1.3,
            91.7,
            "MockDebriefCoachingFaultRecovery_rambling_time_cap_Probe_002"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_003",
            "depth_probe_pivot_shardrebalance",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "DevProductivity_MockDebriefCoaching",
            103,
            4,
            1.45,
            87.0,
            "MockDebriefCoachingShardRebalance_depth_probe_pivot_Probe_003"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_004",
            "level_up_delta_lockcontention",
            "O_N_SQRT_N_MOCKDEBRIEFCOACHING",
            "RealTimeAds_MockDebriefCoaching",
            145,
            5,
            1.6,
            81.1,
            "MockDebriefCoachingLockContention_level_up_delta_Probe_004"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_005",
            "next_drill_assign_invariantaudit",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "DistributedKV_MockDebriefCoaching",
            215,
            1,
            1.75,
            72.4,
            "MockDebriefCoachingInvariantAudit_next_drill_assign_Probe_005"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_006",
            "filler_word_cadence_failoverdrill",
            "O_1_CONST_MOCKDEBRIEFCOACHING",
            "CloudInfra_MockDebriefCoaching",
            45,
            2,
            1.9,
            91.0,
            "MockDebriefCoachingFailoverDrill_filler_word_cadence_Probe_006"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_007",
            "rambling_time_cap_productiontrace",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "HyperScaleDB_MockDebriefCoaching",
            63,
            3,
            2.05,
            96.0,
            "MockDebriefCoachingProductionTrace_rambling_time_cap_Probe_007"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_008",
            "depth_probe_pivot_baseline",
            "O_N_LINEAR_MOCKDEBRIEFCOACHING",
            "DevProductivity_MockDebriefCoaching",
            95,
            4,
            2.2,
            93.1,
            "MockDebriefCoachingBaseline_depth_probe_pivot_Probe_008"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_009",
            "level_up_delta_streamingload",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "RealTimeAds_MockDebriefCoaching",
            133,
            5,
            1.0,
            88.4,
            "MockDebriefCoachingStreamingLoad_level_up_delta_Probe_009"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_010",
            "next_drill_assign_scaleout",
            "O_N_SQRT_N_MOCKDEBRIEFCOACHING",
            "DistributedKV_MockDebriefCoaching",
            175,
            1,
            1.15,
            82.5,
            "MockDebriefCoachingScaleOut_next_drill_assign_Probe_010"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_011",
            "filler_word_cadence_latencybudget",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "CloudInfra_MockDebriefCoaching",
            245,
            2,
            1.3,
            73.8,
            "MockDebriefCoachingLatencyBudget_filler_word_cadence_Probe_011"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_012",
            "rambling_time_cap_memoryceiling",
            "O_1_CONST_MOCKDEBRIEFCOACHING",
            "HyperScaleDB_MockDebriefCoaching",
            75,
            3,
            1.45,
            92.4,
            "MockDebriefCoachingMemoryCeiling_rambling_time_cap_Probe_012"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_013",
            "depth_probe_pivot_regressioncheck",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "DevProductivity_MockDebriefCoaching",
            93,
            4,
            1.6,
            89.4,
            "MockDebriefCoachingRegressionCheck_depth_probe_pivot_Probe_013"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_014",
            "level_up_delta_zerodowntime",
            "O_N_LINEAR_MOCKDEBRIEFCOACHING",
            "RealTimeAds_MockDebriefCoaching",
            125,
            5,
            1.75,
            94.5,
            "MockDebriefCoachingZeroDowntime_level_up_delta_Probe_014"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_015",
            "next_drill_assign_staffreview",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "DistributedKV_MockDebriefCoaching",
            163,
            1,
            1.9,
            89.8,
            "MockDebriefCoachingStaffReview_next_drill_assign_Probe_015"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_016",
            "filler_word_cadence_edgeboundary",
            "O_N_SQRT_N_MOCKDEBRIEFCOACHING",
            "CloudInfra_MockDebriefCoaching",
            205,
            2,
            2.05,
            83.9,
            "MockDebriefCoachingEdgeBoundary_filler_word_cadence_Probe_016"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_017",
            "rambling_time_cap_faultrecovery",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "HyperScaleDB_MockDebriefCoaching",
            190,
            3,
            2.2,
            75.2,
            "MockDebriefCoachingFaultRecovery_rambling_time_cap_Probe_017"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_018",
            "depth_probe_pivot_shardrebalance",
            "O_1_CONST_MOCKDEBRIEFCOACHING",
            "DevProductivity_MockDebriefCoaching",
            20,
            4,
            1.0,
            93.8,
            "MockDebriefCoachingShardRebalance_depth_probe_pivot_Probe_018"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_019",
            "level_up_delta_lockcontention",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "RealTimeAds_MockDebriefCoaching",
            38,
            5,
            1.15,
            90.8,
            "MockDebriefCoachingLockContention_level_up_delta_Probe_019"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_020",
            "next_drill_assign_invariantaudit",
            "O_N_LINEAR_MOCKDEBRIEFCOACHING",
            "DistributedKV_MockDebriefCoaching",
            70,
            1,
            1.3,
            86.1,
            "MockDebriefCoachingInvariantAudit_next_drill_assign_Probe_020"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_021",
            "filler_word_cadence_failoverdrill",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "CloudInfra_MockDebriefCoaching",
            108,
            2,
            1.45,
            91.2,
            "MockDebriefCoachingFailoverDrill_filler_word_cadence_Probe_021"
        ));
        return batch;
    }

    private static List<MockDebriefCoachingScenarioSpec> loadPhaseTwoEntries() {
        List<MockDebriefCoachingScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_022",
            "rambling_time_cap_lockcontention",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "FinTechLedger_MockDebriefCoaching",
            215,
            3,
            1.6,
            78.0,
            "MockDebriefCoachingLockContention_rambling_time_cap_Probe_022"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_023",
            "depth_probe_pivot_invariantaudit",
            "O_1_CONST_MOCKDEBRIEFCOACHING",
            "EdgeSecurity_MockDebriefCoaching",
            45,
            4,
            1.75,
            96.0,
            "MockDebriefCoachingInvariantAudit_depth_probe_pivot_Probe_023"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_024",
            "level_up_delta_failoverdrill",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "CorePlatform_MockDebriefCoaching",
            63,
            5,
            1.9,
            93.6,
            "MockDebriefCoachingFailoverDrill_level_up_delta_Probe_024"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_025",
            "next_drill_assign_productiontrace",
            "O_N_LINEAR_MOCKDEBRIEFCOACHING",
            "AutonomousML_MockDebriefCoaching",
            95,
            1,
            2.05,
            88.9,
            "MockDebriefCoachingProductionTrace_next_drill_assign_Probe_025"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_026",
            "filler_word_cadence_baseline",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "StreamIngest_MockDebriefCoaching",
            133,
            2,
            2.2,
            84.2,
            "MockDebriefCoachingBaseline_filler_word_cadence_Probe_026"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_027",
            "rambling_time_cap_streamingload",
            "O_N_SQRT_N_MOCKDEBRIEFCOACHING",
            "FinTechLedger_MockDebriefCoaching",
            175,
            3,
            1.0,
            78.3,
            "MockDebriefCoachingStreamingLoad_rambling_time_cap_Probe_027"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_028",
            "depth_probe_pivot_scaleout",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "EdgeSecurity_MockDebriefCoaching",
            245,
            4,
            1.15,
            79.4,
            "MockDebriefCoachingScaleOut_depth_probe_pivot_Probe_028"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_029",
            "level_up_delta_latencybudget",
            "O_1_CONST_MOCKDEBRIEFCOACHING",
            "CorePlatform_MockDebriefCoaching",
            75,
            5,
            1.3,
            96.0,
            "MockDebriefCoachingLatencyBudget_level_up_delta_Probe_029"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_030",
            "next_drill_assign_memoryceiling",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "AutonomousML_MockDebriefCoaching",
            93,
            1,
            1.45,
            95.0,
            "MockDebriefCoachingMemoryCeiling_next_drill_assign_Probe_030"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_031",
            "filler_word_cadence_regressioncheck",
            "O_N_LINEAR_MOCKDEBRIEFCOACHING",
            "StreamIngest_MockDebriefCoaching",
            125,
            2,
            1.6,
            90.3,
            "MockDebriefCoachingRegressionCheck_filler_word_cadence_Probe_031"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_032",
            "rambling_time_cap_zerodowntime",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "FinTechLedger_MockDebriefCoaching",
            163,
            3,
            1.75,
            85.6,
            "MockDebriefCoachingZeroDowntime_rambling_time_cap_Probe_032"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_033",
            "depth_probe_pivot_staffreview",
            "O_N_SQRT_N_MOCKDEBRIEFCOACHING",
            "EdgeSecurity_MockDebriefCoaching",
            205,
            4,
            1.9,
            79.7,
            "MockDebriefCoachingStaffReview_depth_probe_pivot_Probe_033"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_034",
            "level_up_delta_edgeboundary",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "CorePlatform_MockDebriefCoaching",
            190,
            5,
            2.05,
            71.0,
            "MockDebriefCoachingEdgeBoundary_level_up_delta_Probe_034"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_035",
            "next_drill_assign_faultrecovery",
            "O_1_CONST_MOCKDEBRIEFCOACHING",
            "AutonomousML_MockDebriefCoaching",
            20,
            1,
            2.2,
            96.0,
            "MockDebriefCoachingFaultRecovery_next_drill_assign_Probe_035"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_036",
            "filler_word_cadence_shardrebalance",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "StreamIngest_MockDebriefCoaching",
            38,
            2,
            1.0,
            96.0,
            "MockDebriefCoachingShardRebalance_filler_word_cadence_Probe_036"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_037",
            "rambling_time_cap_lockcontention",
            "O_N_LINEAR_MOCKDEBRIEFCOACHING",
            "FinTechLedger_MockDebriefCoaching",
            70,
            3,
            1.15,
            91.7,
            "MockDebriefCoachingLockContention_rambling_time_cap_Probe_037"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_038",
            "depth_probe_pivot_invariantaudit",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "EdgeSecurity_MockDebriefCoaching",
            108,
            4,
            1.3,
            87.0,
            "MockDebriefCoachingInvariantAudit_depth_probe_pivot_Probe_038"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_039",
            "level_up_delta_failoverdrill",
            "O_N_SQRT_N_MOCKDEBRIEFCOACHING",
            "CorePlatform_MockDebriefCoaching",
            150,
            5,
            1.45,
            81.1,
            "MockDebriefCoachingFailoverDrill_level_up_delta_Probe_039"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_040",
            "next_drill_assign_productiontrace",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "AutonomousML_MockDebriefCoaching",
            220,
            1,
            1.6,
            72.4,
            "MockDebriefCoachingProductionTrace_next_drill_assign_Probe_040"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_041",
            "filler_word_cadence_baseline",
            "O_1_CONST_MOCKDEBRIEFCOACHING",
            "StreamIngest_MockDebriefCoaching",
            50,
            2,
            1.75,
            91.0,
            "MockDebriefCoachingBaseline_filler_word_cadence_Probe_041"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_042",
            "rambling_time_cap_streamingload",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "FinTechLedger_MockDebriefCoaching",
            68,
            3,
            1.9,
            96.0,
            "MockDebriefCoachingStreamingLoad_rambling_time_cap_Probe_042"
        ));
        return batch;
    }

    private static List<MockDebriefCoachingScenarioSpec> loadPhaseThreeEntries() {
        List<MockDebriefCoachingScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_043",
            "depth_probe_pivot_productiontrace",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "RealTimeAds_MockDebriefCoaching",
            133,
            4,
            2.05,
            89.8,
            "MockDebriefCoachingProductionTrace_depth_probe_pivot_Probe_043"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_044",
            "level_up_delta_baseline",
            "O_N_SQRT_N_MOCKDEBRIEFCOACHING",
            "DistributedKV_MockDebriefCoaching",
            175,
            5,
            2.2,
            83.9,
            "MockDebriefCoachingBaseline_level_up_delta_Probe_044"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_045",
            "next_drill_assign_streamingload",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "CloudInfra_MockDebriefCoaching",
            245,
            1,
            1.0,
            75.2,
            "MockDebriefCoachingStreamingLoad_next_drill_assign_Probe_045"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_046",
            "filler_word_cadence_scaleout",
            "O_1_CONST_MOCKDEBRIEFCOACHING",
            "HyperScaleDB_MockDebriefCoaching",
            75,
            2,
            1.15,
            93.8,
            "MockDebriefCoachingScaleOut_filler_word_cadence_Probe_046"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_047",
            "rambling_time_cap_latencybudget",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "DevProductivity_MockDebriefCoaching",
            93,
            3,
            1.3,
            90.8,
            "MockDebriefCoachingLatencyBudget_rambling_time_cap_Probe_047"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_048",
            "depth_probe_pivot_memoryceiling",
            "O_N_LINEAR_MOCKDEBRIEFCOACHING",
            "RealTimeAds_MockDebriefCoaching",
            125,
            4,
            1.45,
            86.1,
            "MockDebriefCoachingMemoryCeiling_depth_probe_pivot_Probe_048"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_049",
            "level_up_delta_regressioncheck",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "DistributedKV_MockDebriefCoaching",
            163,
            5,
            1.6,
            91.2,
            "MockDebriefCoachingRegressionCheck_level_up_delta_Probe_049"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_050",
            "next_drill_assign_zerodowntime",
            "O_N_SQRT_N_MOCKDEBRIEFCOACHING",
            "CloudInfra_MockDebriefCoaching",
            205,
            1,
            1.75,
            85.3,
            "MockDebriefCoachingZeroDowntime_next_drill_assign_Probe_050"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_051",
            "filler_word_cadence_staffreview",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "HyperScaleDB_MockDebriefCoaching",
            190,
            2,
            1.9,
            76.6,
            "MockDebriefCoachingStaffReview_filler_word_cadence_Probe_051"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_052",
            "rambling_time_cap_edgeboundary",
            "O_1_CONST_MOCKDEBRIEFCOACHING",
            "DevProductivity_MockDebriefCoaching",
            20,
            3,
            2.05,
            95.2,
            "MockDebriefCoachingEdgeBoundary_rambling_time_cap_Probe_052"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_053",
            "depth_probe_pivot_faultrecovery",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "RealTimeAds_MockDebriefCoaching",
            38,
            4,
            2.2,
            92.2,
            "MockDebriefCoachingFaultRecovery_depth_probe_pivot_Probe_053"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_054",
            "level_up_delta_shardrebalance",
            "O_N_LINEAR_MOCKDEBRIEFCOACHING",
            "DistributedKV_MockDebriefCoaching",
            70,
            5,
            1.0,
            87.5,
            "MockDebriefCoachingShardRebalance_level_up_delta_Probe_054"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_055",
            "next_drill_assign_lockcontention",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "CloudInfra_MockDebriefCoaching",
            108,
            1,
            1.15,
            82.8,
            "MockDebriefCoachingLockContention_next_drill_assign_Probe_055"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_056",
            "filler_word_cadence_invariantaudit",
            "O_N_SQRT_N_MOCKDEBRIEFCOACHING",
            "HyperScaleDB_MockDebriefCoaching",
            150,
            2,
            1.3,
            86.7,
            "MockDebriefCoachingInvariantAudit_filler_word_cadence_Probe_056"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_057",
            "rambling_time_cap_failoverdrill",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "DevProductivity_MockDebriefCoaching",
            220,
            3,
            1.45,
            78.0,
            "MockDebriefCoachingFailoverDrill_rambling_time_cap_Probe_057"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_058",
            "depth_probe_pivot_productiontrace",
            "O_1_CONST_MOCKDEBRIEFCOACHING",
            "RealTimeAds_MockDebriefCoaching",
            50,
            4,
            1.6,
            96.0,
            "MockDebriefCoachingProductionTrace_depth_probe_pivot_Probe_058"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_059",
            "level_up_delta_baseline",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "DistributedKV_MockDebriefCoaching",
            68,
            5,
            1.75,
            93.6,
            "MockDebriefCoachingBaseline_level_up_delta_Probe_059"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_060",
            "next_drill_assign_streamingload",
            "O_N_LINEAR_MOCKDEBRIEFCOACHING",
            "CloudInfra_MockDebriefCoaching",
            100,
            1,
            1.9,
            88.9,
            "MockDebriefCoachingStreamingLoad_next_drill_assign_Probe_060"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_061",
            "filler_word_cadence_scaleout",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "HyperScaleDB_MockDebriefCoaching",
            138,
            2,
            2.05,
            84.2,
            "MockDebriefCoachingScaleOut_filler_word_cadence_Probe_061"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_062",
            "rambling_time_cap_latencybudget",
            "O_N_SQRT_N_MOCKDEBRIEFCOACHING",
            "DevProductivity_MockDebriefCoaching",
            180,
            3,
            2.2,
            78.3,
            "MockDebriefCoachingLatencyBudget_rambling_time_cap_Probe_062"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_063",
            "depth_probe_pivot_memoryceiling",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "RealTimeAds_MockDebriefCoaching",
            250,
            4,
            1.0,
            79.4,
            "MockDebriefCoachingMemoryCeiling_depth_probe_pivot_Probe_063"
        ));
        return batch;
    }

    private static List<MockDebriefCoachingScenarioSpec> loadPhaseFourEntries() {
        List<MockDebriefCoachingScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_064",
            "level_up_delta_scaleout",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "AutonomousML_MockDebriefCoaching",
            93,
            5,
            1.15,
            96.0,
            "MockDebriefCoachingScaleOut_level_up_delta_Probe_064"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_065",
            "next_drill_assign_latencybudget",
            "O_N_LINEAR_MOCKDEBRIEFCOACHING",
            "StreamIngest_MockDebriefCoaching",
            125,
            1,
            1.3,
            91.7,
            "MockDebriefCoachingLatencyBudget_next_drill_assign_Probe_065"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_066",
            "filler_word_cadence_memoryceiling",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "FinTechLedger_MockDebriefCoaching",
            163,
            2,
            1.45,
            87.0,
            "MockDebriefCoachingMemoryCeiling_filler_word_cadence_Probe_066"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_067",
            "rambling_time_cap_regressioncheck",
            "O_N_SQRT_N_MOCKDEBRIEFCOACHING",
            "EdgeSecurity_MockDebriefCoaching",
            205,
            3,
            1.6,
            81.1,
            "MockDebriefCoachingRegressionCheck_rambling_time_cap_Probe_067"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_068",
            "depth_probe_pivot_zerodowntime",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "CorePlatform_MockDebriefCoaching",
            190,
            4,
            1.75,
            72.4,
            "MockDebriefCoachingZeroDowntime_depth_probe_pivot_Probe_068"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_069",
            "level_up_delta_staffreview",
            "O_1_CONST_MOCKDEBRIEFCOACHING",
            "AutonomousML_MockDebriefCoaching",
            20,
            5,
            1.9,
            91.0,
            "MockDebriefCoachingStaffReview_level_up_delta_Probe_069"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_070",
            "next_drill_assign_edgeboundary",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "StreamIngest_MockDebriefCoaching",
            38,
            1,
            2.05,
            96.0,
            "MockDebriefCoachingEdgeBoundary_next_drill_assign_Probe_070"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_071",
            "filler_word_cadence_faultrecovery",
            "O_N_LINEAR_MOCKDEBRIEFCOACHING",
            "FinTechLedger_MockDebriefCoaching",
            70,
            2,
            2.2,
            93.1,
            "MockDebriefCoachingFaultRecovery_filler_word_cadence_Probe_071"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_072",
            "rambling_time_cap_shardrebalance",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "EdgeSecurity_MockDebriefCoaching",
            108,
            3,
            1.0,
            88.4,
            "MockDebriefCoachingShardRebalance_rambling_time_cap_Probe_072"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_073",
            "depth_probe_pivot_lockcontention",
            "O_N_SQRT_N_MOCKDEBRIEFCOACHING",
            "CorePlatform_MockDebriefCoaching",
            150,
            4,
            1.15,
            82.5,
            "MockDebriefCoachingLockContention_depth_probe_pivot_Probe_073"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_074",
            "level_up_delta_invariantaudit",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "AutonomousML_MockDebriefCoaching",
            220,
            5,
            1.3,
            73.8,
            "MockDebriefCoachingInvariantAudit_level_up_delta_Probe_074"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_075",
            "next_drill_assign_failoverdrill",
            "O_1_CONST_MOCKDEBRIEFCOACHING",
            "StreamIngest_MockDebriefCoaching",
            50,
            1,
            1.45,
            92.4,
            "MockDebriefCoachingFailoverDrill_next_drill_assign_Probe_075"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_076",
            "filler_word_cadence_productiontrace",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "FinTechLedger_MockDebriefCoaching",
            68,
            2,
            1.6,
            89.4,
            "MockDebriefCoachingProductionTrace_filler_word_cadence_Probe_076"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_077",
            "rambling_time_cap_baseline",
            "O_N_LINEAR_MOCKDEBRIEFCOACHING",
            "EdgeSecurity_MockDebriefCoaching",
            100,
            3,
            1.75,
            94.5,
            "MockDebriefCoachingBaseline_rambling_time_cap_Probe_077"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_078",
            "depth_probe_pivot_streamingload",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "CorePlatform_MockDebriefCoaching",
            138,
            4,
            1.9,
            89.8,
            "MockDebriefCoachingStreamingLoad_depth_probe_pivot_Probe_078"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_079",
            "level_up_delta_scaleout",
            "O_N_SQRT_N_MOCKDEBRIEFCOACHING",
            "AutonomousML_MockDebriefCoaching",
            180,
            5,
            2.05,
            83.9,
            "MockDebriefCoachingScaleOut_level_up_delta_Probe_079"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_080",
            "next_drill_assign_latencybudget",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "StreamIngest_MockDebriefCoaching",
            250,
            1,
            2.2,
            75.2,
            "MockDebriefCoachingLatencyBudget_next_drill_assign_Probe_080"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_081",
            "filler_word_cadence_memoryceiling",
            "O_1_CONST_MOCKDEBRIEFCOACHING",
            "FinTechLedger_MockDebriefCoaching",
            80,
            2,
            1.0,
            93.8,
            "MockDebriefCoachingMemoryCeiling_filler_word_cadence_Probe_081"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_082",
            "rambling_time_cap_regressioncheck",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "EdgeSecurity_MockDebriefCoaching",
            98,
            3,
            1.15,
            90.8,
            "MockDebriefCoachingRegressionCheck_rambling_time_cap_Probe_082"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_083",
            "depth_probe_pivot_zerodowntime",
            "O_N_LINEAR_MOCKDEBRIEFCOACHING",
            "CorePlatform_MockDebriefCoaching",
            130,
            4,
            1.3,
            86.1,
            "MockDebriefCoachingZeroDowntime_depth_probe_pivot_Probe_083"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_084",
            "level_up_delta_staffreview",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "AutonomousML_MockDebriefCoaching",
            168,
            5,
            1.45,
            91.2,
            "MockDebriefCoachingStaffReview_level_up_delta_Probe_084"
        ));
        return batch;
    }

    private static List<MockDebriefCoachingScenarioSpec> loadPhaseFiveEntries() {
        List<MockDebriefCoachingScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_085",
            "next_drill_assign_regressioncheck",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "HyperScaleDB_MockDebriefCoaching",
            190,
            1,
            1.6,
            78.0,
            "MockDebriefCoachingRegressionCheck_next_drill_assign_Probe_085"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_086",
            "filler_word_cadence_zerodowntime",
            "O_1_CONST_MOCKDEBRIEFCOACHING",
            "DevProductivity_MockDebriefCoaching",
            20,
            2,
            1.75,
            96.0,
            "MockDebriefCoachingZeroDowntime_filler_word_cadence_Probe_086"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_087",
            "rambling_time_cap_staffreview",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "RealTimeAds_MockDebriefCoaching",
            38,
            3,
            1.9,
            93.6,
            "MockDebriefCoachingStaffReview_rambling_time_cap_Probe_087"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_088",
            "depth_probe_pivot_edgeboundary",
            "O_N_LINEAR_MOCKDEBRIEFCOACHING",
            "DistributedKV_MockDebriefCoaching",
            70,
            4,
            2.05,
            88.9,
            "MockDebriefCoachingEdgeBoundary_depth_probe_pivot_Probe_088"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_089",
            "level_up_delta_faultrecovery",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "CloudInfra_MockDebriefCoaching",
            108,
            5,
            2.2,
            84.2,
            "MockDebriefCoachingFaultRecovery_level_up_delta_Probe_089"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_090",
            "next_drill_assign_shardrebalance",
            "O_N_SQRT_N_MOCKDEBRIEFCOACHING",
            "HyperScaleDB_MockDebriefCoaching",
            150,
            1,
            1.0,
            78.3,
            "MockDebriefCoachingShardRebalance_next_drill_assign_Probe_090"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_091",
            "filler_word_cadence_lockcontention",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "DevProductivity_MockDebriefCoaching",
            220,
            2,
            1.15,
            79.4,
            "MockDebriefCoachingLockContention_filler_word_cadence_Probe_091"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_092",
            "rambling_time_cap_invariantaudit",
            "O_1_CONST_MOCKDEBRIEFCOACHING",
            "RealTimeAds_MockDebriefCoaching",
            50,
            3,
            1.3,
            96.0,
            "MockDebriefCoachingInvariantAudit_rambling_time_cap_Probe_092"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_093",
            "depth_probe_pivot_failoverdrill",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "DistributedKV_MockDebriefCoaching",
            68,
            4,
            1.45,
            95.0,
            "MockDebriefCoachingFailoverDrill_depth_probe_pivot_Probe_093"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_094",
            "level_up_delta_productiontrace",
            "O_N_LINEAR_MOCKDEBRIEFCOACHING",
            "CloudInfra_MockDebriefCoaching",
            100,
            5,
            1.6,
            90.3,
            "MockDebriefCoachingProductionTrace_level_up_delta_Probe_094"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_095",
            "next_drill_assign_baseline",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "HyperScaleDB_MockDebriefCoaching",
            138,
            1,
            1.75,
            85.6,
            "MockDebriefCoachingBaseline_next_drill_assign_Probe_095"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_096",
            "filler_word_cadence_streamingload",
            "O_N_SQRT_N_MOCKDEBRIEFCOACHING",
            "DevProductivity_MockDebriefCoaching",
            180,
            2,
            1.9,
            79.7,
            "MockDebriefCoachingStreamingLoad_filler_word_cadence_Probe_096"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_097",
            "rambling_time_cap_scaleout",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "RealTimeAds_MockDebriefCoaching",
            250,
            3,
            2.05,
            71.0,
            "MockDebriefCoachingScaleOut_rambling_time_cap_Probe_097"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_098",
            "depth_probe_pivot_latencybudget",
            "O_1_CONST_MOCKDEBRIEFCOACHING",
            "DistributedKV_MockDebriefCoaching",
            80,
            4,
            2.2,
            96.0,
            "MockDebriefCoachingLatencyBudget_depth_probe_pivot_Probe_098"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_099",
            "level_up_delta_memoryceiling",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "CloudInfra_MockDebriefCoaching",
            98,
            5,
            1.0,
            96.0,
            "MockDebriefCoachingMemoryCeiling_level_up_delta_Probe_099"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_100",
            "next_drill_assign_regressioncheck",
            "O_N_LINEAR_MOCKDEBRIEFCOACHING",
            "HyperScaleDB_MockDebriefCoaching",
            130,
            1,
            1.15,
            91.7,
            "MockDebriefCoachingRegressionCheck_next_drill_assign_Probe_100"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_filler_word_cadence_101",
            "filler_word_cadence_zerodowntime",
            "O_N_LOG_N_MOCKDEBRIEFCOACHING",
            "DevProductivity_MockDebriefCoaching",
            168,
            2,
            1.3,
            87.0,
            "MockDebriefCoachingZeroDowntime_filler_word_cadence_Probe_101"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_rambling_time_cap_102",
            "rambling_time_cap_staffreview",
            "O_N_SQRT_N_MOCKDEBRIEFCOACHING",
            "RealTimeAds_MockDebriefCoaching",
            125,
            3,
            1.45,
            81.1,
            "MockDebriefCoachingStaffReview_rambling_time_cap_Probe_102"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_depth_probe_pivot_103",
            "depth_probe_pivot_edgeboundary",
            "O_N_2_QUAD_MOCKDEBRIEFCOACHING",
            "DistributedKV_MockDebriefCoaching",
            195,
            4,
            1.6,
            72.4,
            "MockDebriefCoachingEdgeBoundary_depth_probe_pivot_Probe_103"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_level_up_delta_104",
            "level_up_delta_faultrecovery",
            "O_1_CONST_MOCKDEBRIEFCOACHING",
            "CloudInfra_MockDebriefCoaching",
            25,
            5,
            1.75,
            91.0,
            "MockDebriefCoachingFaultRecovery_level_up_delta_Probe_104"
        ));
        batch.add(new MockDebriefCoachingScenarioSpec(
            "mock_debrief_coaching_next_drill_assign_105",
            "next_drill_assign_shardrebalance",
            "O_LOG_N_MOCKDEBRIEFCOACHING",
            "HyperScaleDB_MockDebriefCoaching",
            43,
            1,
            1.9,
            96.0,
            "MockDebriefCoachingShardRebalance_next_drill_assign_Probe_105"
        ));
        return batch;
    }

    public double computeMockDebriefCoachingFillerWordCadenceMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MockDebriefCoaching.filler_word_cadence");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeMockDebriefCoachingRamblingTimeCapMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MockDebriefCoaching.rambling_time_cap");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeMockDebriefCoachingDepthProbePivotMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MockDebriefCoaching.depth_probe_pivot");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeMockDebriefCoachingLevelUpDeltaMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MockDebriefCoaching.level_up_delta");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeMockDebriefCoachingNextDrillAssignMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for MockDebriefCoaching.next_drill_assign");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
