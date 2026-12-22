package com.skillforge.curriculum.linearpatterns;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class IntervalSweepLineCurriculumModule {

    public record IntervalSweepLineScenarioSpec(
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

    public record IntervalSweepLineEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<IntervalSweepLineScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, IntervalSweepLineScenarioSpec> registryIndex = new LinkedHashMap<>();

    public IntervalSweepLineCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<IntervalSweepLineScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public IntervalSweepLineEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<IntervalSweepLineScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new IntervalSweepLineEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<IntervalSweepLineScenarioSpec> loadPhaseOneEntries() {
        List<IntervalSweepLineScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_001",
            "meeting_rooms_edgeboundary",
            "O_LOG_N_INTERVALSWEEPLINE",
            "CloudInfra_IntervalSweepLine",
            33,
            2,
            1.15,
            96.0,
            "IntervalSweepLineEdgeBoundary_meeting_rooms_Probe_001"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_002",
            "merge_intervals_faultrecovery",
            "O_N_LINEAR_INTERVALSWEEPLINE",
            "HyperScaleDB_IntervalSweepLine",
            65,
            3,
            1.3,
            91.7,
            "IntervalSweepLineFaultRecovery_merge_intervals_Probe_002"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_003",
            "skyline_heap_shardrebalance",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "DevProductivity_IntervalSweepLine",
            103,
            4,
            1.45,
            87.0,
            "IntervalSweepLineShardRebalance_skyline_heap_Probe_003"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_004",
            "point_coverage_lockcontention",
            "O_N_SQRT_N_INTERVALSWEEPLINE",
            "RealTimeAds_IntervalSweepLine",
            145,
            5,
            1.6,
            81.1,
            "IntervalSweepLineLockContention_point_coverage_Probe_004"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_005",
            "disjoint_events_invariantaudit",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "DistributedKV_IntervalSweepLine",
            215,
            1,
            1.75,
            72.4,
            "IntervalSweepLineInvariantAudit_disjoint_events_Probe_005"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_006",
            "meeting_rooms_failoverdrill",
            "O_1_CONST_INTERVALSWEEPLINE",
            "CloudInfra_IntervalSweepLine",
            45,
            2,
            1.9,
            91.0,
            "IntervalSweepLineFailoverDrill_meeting_rooms_Probe_006"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_007",
            "merge_intervals_productiontrace",
            "O_LOG_N_INTERVALSWEEPLINE",
            "HyperScaleDB_IntervalSweepLine",
            63,
            3,
            2.05,
            96.0,
            "IntervalSweepLineProductionTrace_merge_intervals_Probe_007"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_008",
            "skyline_heap_baseline",
            "O_N_LINEAR_INTERVALSWEEPLINE",
            "DevProductivity_IntervalSweepLine",
            95,
            4,
            2.2,
            93.1,
            "IntervalSweepLineBaseline_skyline_heap_Probe_008"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_009",
            "point_coverage_streamingload",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "RealTimeAds_IntervalSweepLine",
            133,
            5,
            1.0,
            88.4,
            "IntervalSweepLineStreamingLoad_point_coverage_Probe_009"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_010",
            "disjoint_events_scaleout",
            "O_N_SQRT_N_INTERVALSWEEPLINE",
            "DistributedKV_IntervalSweepLine",
            175,
            1,
            1.15,
            82.5,
            "IntervalSweepLineScaleOut_disjoint_events_Probe_010"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_011",
            "meeting_rooms_latencybudget",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "CloudInfra_IntervalSweepLine",
            245,
            2,
            1.3,
            73.8,
            "IntervalSweepLineLatencyBudget_meeting_rooms_Probe_011"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_012",
            "merge_intervals_memoryceiling",
            "O_1_CONST_INTERVALSWEEPLINE",
            "HyperScaleDB_IntervalSweepLine",
            75,
            3,
            1.45,
            92.4,
            "IntervalSweepLineMemoryCeiling_merge_intervals_Probe_012"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_013",
            "skyline_heap_regressioncheck",
            "O_LOG_N_INTERVALSWEEPLINE",
            "DevProductivity_IntervalSweepLine",
            93,
            4,
            1.6,
            89.4,
            "IntervalSweepLineRegressionCheck_skyline_heap_Probe_013"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_014",
            "point_coverage_zerodowntime",
            "O_N_LINEAR_INTERVALSWEEPLINE",
            "RealTimeAds_IntervalSweepLine",
            125,
            5,
            1.75,
            94.5,
            "IntervalSweepLineZeroDowntime_point_coverage_Probe_014"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_015",
            "disjoint_events_staffreview",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "DistributedKV_IntervalSweepLine",
            163,
            1,
            1.9,
            89.8,
            "IntervalSweepLineStaffReview_disjoint_events_Probe_015"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_016",
            "meeting_rooms_edgeboundary",
            "O_N_SQRT_N_INTERVALSWEEPLINE",
            "CloudInfra_IntervalSweepLine",
            205,
            2,
            2.05,
            83.9,
            "IntervalSweepLineEdgeBoundary_meeting_rooms_Probe_016"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_017",
            "merge_intervals_faultrecovery",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "HyperScaleDB_IntervalSweepLine",
            190,
            3,
            2.2,
            75.2,
            "IntervalSweepLineFaultRecovery_merge_intervals_Probe_017"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_018",
            "skyline_heap_shardrebalance",
            "O_1_CONST_INTERVALSWEEPLINE",
            "DevProductivity_IntervalSweepLine",
            20,
            4,
            1.0,
            93.8,
            "IntervalSweepLineShardRebalance_skyline_heap_Probe_018"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_019",
            "point_coverage_lockcontention",
            "O_LOG_N_INTERVALSWEEPLINE",
            "RealTimeAds_IntervalSweepLine",
            38,
            5,
            1.15,
            90.8,
            "IntervalSweepLineLockContention_point_coverage_Probe_019"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_020",
            "disjoint_events_invariantaudit",
            "O_N_LINEAR_INTERVALSWEEPLINE",
            "DistributedKV_IntervalSweepLine",
            70,
            1,
            1.3,
            86.1,
            "IntervalSweepLineInvariantAudit_disjoint_events_Probe_020"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_021",
            "meeting_rooms_failoverdrill",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "CloudInfra_IntervalSweepLine",
            108,
            2,
            1.45,
            91.2,
            "IntervalSweepLineFailoverDrill_meeting_rooms_Probe_021"
        ));
        return batch;
    }

    private static List<IntervalSweepLineScenarioSpec> loadPhaseTwoEntries() {
        List<IntervalSweepLineScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_022",
            "merge_intervals_lockcontention",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "FinTechLedger_IntervalSweepLine",
            215,
            3,
            1.6,
            78.0,
            "IntervalSweepLineLockContention_merge_intervals_Probe_022"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_023",
            "skyline_heap_invariantaudit",
            "O_1_CONST_INTERVALSWEEPLINE",
            "EdgeSecurity_IntervalSweepLine",
            45,
            4,
            1.75,
            96.0,
            "IntervalSweepLineInvariantAudit_skyline_heap_Probe_023"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_024",
            "point_coverage_failoverdrill",
            "O_LOG_N_INTERVALSWEEPLINE",
            "CorePlatform_IntervalSweepLine",
            63,
            5,
            1.9,
            93.6,
            "IntervalSweepLineFailoverDrill_point_coverage_Probe_024"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_025",
            "disjoint_events_productiontrace",
            "O_N_LINEAR_INTERVALSWEEPLINE",
            "AutonomousML_IntervalSweepLine",
            95,
            1,
            2.05,
            88.9,
            "IntervalSweepLineProductionTrace_disjoint_events_Probe_025"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_026",
            "meeting_rooms_baseline",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "StreamIngest_IntervalSweepLine",
            133,
            2,
            2.2,
            84.2,
            "IntervalSweepLineBaseline_meeting_rooms_Probe_026"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_027",
            "merge_intervals_streamingload",
            "O_N_SQRT_N_INTERVALSWEEPLINE",
            "FinTechLedger_IntervalSweepLine",
            175,
            3,
            1.0,
            78.3,
            "IntervalSweepLineStreamingLoad_merge_intervals_Probe_027"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_028",
            "skyline_heap_scaleout",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "EdgeSecurity_IntervalSweepLine",
            245,
            4,
            1.15,
            79.4,
            "IntervalSweepLineScaleOut_skyline_heap_Probe_028"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_029",
            "point_coverage_latencybudget",
            "O_1_CONST_INTERVALSWEEPLINE",
            "CorePlatform_IntervalSweepLine",
            75,
            5,
            1.3,
            96.0,
            "IntervalSweepLineLatencyBudget_point_coverage_Probe_029"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_030",
            "disjoint_events_memoryceiling",
            "O_LOG_N_INTERVALSWEEPLINE",
            "AutonomousML_IntervalSweepLine",
            93,
            1,
            1.45,
            95.0,
            "IntervalSweepLineMemoryCeiling_disjoint_events_Probe_030"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_031",
            "meeting_rooms_regressioncheck",
            "O_N_LINEAR_INTERVALSWEEPLINE",
            "StreamIngest_IntervalSweepLine",
            125,
            2,
            1.6,
            90.3,
            "IntervalSweepLineRegressionCheck_meeting_rooms_Probe_031"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_032",
            "merge_intervals_zerodowntime",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "FinTechLedger_IntervalSweepLine",
            163,
            3,
            1.75,
            85.6,
            "IntervalSweepLineZeroDowntime_merge_intervals_Probe_032"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_033",
            "skyline_heap_staffreview",
            "O_N_SQRT_N_INTERVALSWEEPLINE",
            "EdgeSecurity_IntervalSweepLine",
            205,
            4,
            1.9,
            79.7,
            "IntervalSweepLineStaffReview_skyline_heap_Probe_033"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_034",
            "point_coverage_edgeboundary",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "CorePlatform_IntervalSweepLine",
            190,
            5,
            2.05,
            71.0,
            "IntervalSweepLineEdgeBoundary_point_coverage_Probe_034"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_035",
            "disjoint_events_faultrecovery",
            "O_1_CONST_INTERVALSWEEPLINE",
            "AutonomousML_IntervalSweepLine",
            20,
            1,
            2.2,
            96.0,
            "IntervalSweepLineFaultRecovery_disjoint_events_Probe_035"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_036",
            "meeting_rooms_shardrebalance",
            "O_LOG_N_INTERVALSWEEPLINE",
            "StreamIngest_IntervalSweepLine",
            38,
            2,
            1.0,
            96.0,
            "IntervalSweepLineShardRebalance_meeting_rooms_Probe_036"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_037",
            "merge_intervals_lockcontention",
            "O_N_LINEAR_INTERVALSWEEPLINE",
            "FinTechLedger_IntervalSweepLine",
            70,
            3,
            1.15,
            91.7,
            "IntervalSweepLineLockContention_merge_intervals_Probe_037"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_038",
            "skyline_heap_invariantaudit",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "EdgeSecurity_IntervalSweepLine",
            108,
            4,
            1.3,
            87.0,
            "IntervalSweepLineInvariantAudit_skyline_heap_Probe_038"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_039",
            "point_coverage_failoverdrill",
            "O_N_SQRT_N_INTERVALSWEEPLINE",
            "CorePlatform_IntervalSweepLine",
            150,
            5,
            1.45,
            81.1,
            "IntervalSweepLineFailoverDrill_point_coverage_Probe_039"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_040",
            "disjoint_events_productiontrace",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "AutonomousML_IntervalSweepLine",
            220,
            1,
            1.6,
            72.4,
            "IntervalSweepLineProductionTrace_disjoint_events_Probe_040"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_041",
            "meeting_rooms_baseline",
            "O_1_CONST_INTERVALSWEEPLINE",
            "StreamIngest_IntervalSweepLine",
            50,
            2,
            1.75,
            91.0,
            "IntervalSweepLineBaseline_meeting_rooms_Probe_041"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_042",
            "merge_intervals_streamingload",
            "O_LOG_N_INTERVALSWEEPLINE",
            "FinTechLedger_IntervalSweepLine",
            68,
            3,
            1.9,
            96.0,
            "IntervalSweepLineStreamingLoad_merge_intervals_Probe_042"
        ));
        return batch;
    }

    private static List<IntervalSweepLineScenarioSpec> loadPhaseThreeEntries() {
        List<IntervalSweepLineScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_043",
            "skyline_heap_productiontrace",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "RealTimeAds_IntervalSweepLine",
            133,
            4,
            2.05,
            89.8,
            "IntervalSweepLineProductionTrace_skyline_heap_Probe_043"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_044",
            "point_coverage_baseline",
            "O_N_SQRT_N_INTERVALSWEEPLINE",
            "DistributedKV_IntervalSweepLine",
            175,
            5,
            2.2,
            83.9,
            "IntervalSweepLineBaseline_point_coverage_Probe_044"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_045",
            "disjoint_events_streamingload",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "CloudInfra_IntervalSweepLine",
            245,
            1,
            1.0,
            75.2,
            "IntervalSweepLineStreamingLoad_disjoint_events_Probe_045"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_046",
            "meeting_rooms_scaleout",
            "O_1_CONST_INTERVALSWEEPLINE",
            "HyperScaleDB_IntervalSweepLine",
            75,
            2,
            1.15,
            93.8,
            "IntervalSweepLineScaleOut_meeting_rooms_Probe_046"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_047",
            "merge_intervals_latencybudget",
            "O_LOG_N_INTERVALSWEEPLINE",
            "DevProductivity_IntervalSweepLine",
            93,
            3,
            1.3,
            90.8,
            "IntervalSweepLineLatencyBudget_merge_intervals_Probe_047"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_048",
            "skyline_heap_memoryceiling",
            "O_N_LINEAR_INTERVALSWEEPLINE",
            "RealTimeAds_IntervalSweepLine",
            125,
            4,
            1.45,
            86.1,
            "IntervalSweepLineMemoryCeiling_skyline_heap_Probe_048"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_049",
            "point_coverage_regressioncheck",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "DistributedKV_IntervalSweepLine",
            163,
            5,
            1.6,
            91.2,
            "IntervalSweepLineRegressionCheck_point_coverage_Probe_049"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_050",
            "disjoint_events_zerodowntime",
            "O_N_SQRT_N_INTERVALSWEEPLINE",
            "CloudInfra_IntervalSweepLine",
            205,
            1,
            1.75,
            85.3,
            "IntervalSweepLineZeroDowntime_disjoint_events_Probe_050"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_051",
            "meeting_rooms_staffreview",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "HyperScaleDB_IntervalSweepLine",
            190,
            2,
            1.9,
            76.6,
            "IntervalSweepLineStaffReview_meeting_rooms_Probe_051"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_052",
            "merge_intervals_edgeboundary",
            "O_1_CONST_INTERVALSWEEPLINE",
            "DevProductivity_IntervalSweepLine",
            20,
            3,
            2.05,
            95.2,
            "IntervalSweepLineEdgeBoundary_merge_intervals_Probe_052"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_053",
            "skyline_heap_faultrecovery",
            "O_LOG_N_INTERVALSWEEPLINE",
            "RealTimeAds_IntervalSweepLine",
            38,
            4,
            2.2,
            92.2,
            "IntervalSweepLineFaultRecovery_skyline_heap_Probe_053"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_054",
            "point_coverage_shardrebalance",
            "O_N_LINEAR_INTERVALSWEEPLINE",
            "DistributedKV_IntervalSweepLine",
            70,
            5,
            1.0,
            87.5,
            "IntervalSweepLineShardRebalance_point_coverage_Probe_054"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_055",
            "disjoint_events_lockcontention",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "CloudInfra_IntervalSweepLine",
            108,
            1,
            1.15,
            82.8,
            "IntervalSweepLineLockContention_disjoint_events_Probe_055"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_056",
            "meeting_rooms_invariantaudit",
            "O_N_SQRT_N_INTERVALSWEEPLINE",
            "HyperScaleDB_IntervalSweepLine",
            150,
            2,
            1.3,
            86.7,
            "IntervalSweepLineInvariantAudit_meeting_rooms_Probe_056"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_057",
            "merge_intervals_failoverdrill",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "DevProductivity_IntervalSweepLine",
            220,
            3,
            1.45,
            78.0,
            "IntervalSweepLineFailoverDrill_merge_intervals_Probe_057"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_058",
            "skyline_heap_productiontrace",
            "O_1_CONST_INTERVALSWEEPLINE",
            "RealTimeAds_IntervalSweepLine",
            50,
            4,
            1.6,
            96.0,
            "IntervalSweepLineProductionTrace_skyline_heap_Probe_058"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_059",
            "point_coverage_baseline",
            "O_LOG_N_INTERVALSWEEPLINE",
            "DistributedKV_IntervalSweepLine",
            68,
            5,
            1.75,
            93.6,
            "IntervalSweepLineBaseline_point_coverage_Probe_059"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_060",
            "disjoint_events_streamingload",
            "O_N_LINEAR_INTERVALSWEEPLINE",
            "CloudInfra_IntervalSweepLine",
            100,
            1,
            1.9,
            88.9,
            "IntervalSweepLineStreamingLoad_disjoint_events_Probe_060"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_061",
            "meeting_rooms_scaleout",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "HyperScaleDB_IntervalSweepLine",
            138,
            2,
            2.05,
            84.2,
            "IntervalSweepLineScaleOut_meeting_rooms_Probe_061"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_062",
            "merge_intervals_latencybudget",
            "O_N_SQRT_N_INTERVALSWEEPLINE",
            "DevProductivity_IntervalSweepLine",
            180,
            3,
            2.2,
            78.3,
            "IntervalSweepLineLatencyBudget_merge_intervals_Probe_062"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_063",
            "skyline_heap_memoryceiling",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "RealTimeAds_IntervalSweepLine",
            250,
            4,
            1.0,
            79.4,
            "IntervalSweepLineMemoryCeiling_skyline_heap_Probe_063"
        ));
        return batch;
    }

    private static List<IntervalSweepLineScenarioSpec> loadPhaseFourEntries() {
        List<IntervalSweepLineScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_064",
            "point_coverage_scaleout",
            "O_LOG_N_INTERVALSWEEPLINE",
            "AutonomousML_IntervalSweepLine",
            93,
            5,
            1.15,
            96.0,
            "IntervalSweepLineScaleOut_point_coverage_Probe_064"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_065",
            "disjoint_events_latencybudget",
            "O_N_LINEAR_INTERVALSWEEPLINE",
            "StreamIngest_IntervalSweepLine",
            125,
            1,
            1.3,
            91.7,
            "IntervalSweepLineLatencyBudget_disjoint_events_Probe_065"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_066",
            "meeting_rooms_memoryceiling",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "FinTechLedger_IntervalSweepLine",
            163,
            2,
            1.45,
            87.0,
            "IntervalSweepLineMemoryCeiling_meeting_rooms_Probe_066"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_067",
            "merge_intervals_regressioncheck",
            "O_N_SQRT_N_INTERVALSWEEPLINE",
            "EdgeSecurity_IntervalSweepLine",
            205,
            3,
            1.6,
            81.1,
            "IntervalSweepLineRegressionCheck_merge_intervals_Probe_067"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_068",
            "skyline_heap_zerodowntime",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "CorePlatform_IntervalSweepLine",
            190,
            4,
            1.75,
            72.4,
            "IntervalSweepLineZeroDowntime_skyline_heap_Probe_068"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_069",
            "point_coverage_staffreview",
            "O_1_CONST_INTERVALSWEEPLINE",
            "AutonomousML_IntervalSweepLine",
            20,
            5,
            1.9,
            91.0,
            "IntervalSweepLineStaffReview_point_coverage_Probe_069"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_070",
            "disjoint_events_edgeboundary",
            "O_LOG_N_INTERVALSWEEPLINE",
            "StreamIngest_IntervalSweepLine",
            38,
            1,
            2.05,
            96.0,
            "IntervalSweepLineEdgeBoundary_disjoint_events_Probe_070"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_071",
            "meeting_rooms_faultrecovery",
            "O_N_LINEAR_INTERVALSWEEPLINE",
            "FinTechLedger_IntervalSweepLine",
            70,
            2,
            2.2,
            93.1,
            "IntervalSweepLineFaultRecovery_meeting_rooms_Probe_071"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_072",
            "merge_intervals_shardrebalance",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "EdgeSecurity_IntervalSweepLine",
            108,
            3,
            1.0,
            88.4,
            "IntervalSweepLineShardRebalance_merge_intervals_Probe_072"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_073",
            "skyline_heap_lockcontention",
            "O_N_SQRT_N_INTERVALSWEEPLINE",
            "CorePlatform_IntervalSweepLine",
            150,
            4,
            1.15,
            82.5,
            "IntervalSweepLineLockContention_skyline_heap_Probe_073"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_074",
            "point_coverage_invariantaudit",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "AutonomousML_IntervalSweepLine",
            220,
            5,
            1.3,
            73.8,
            "IntervalSweepLineInvariantAudit_point_coverage_Probe_074"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_075",
            "disjoint_events_failoverdrill",
            "O_1_CONST_INTERVALSWEEPLINE",
            "StreamIngest_IntervalSweepLine",
            50,
            1,
            1.45,
            92.4,
            "IntervalSweepLineFailoverDrill_disjoint_events_Probe_075"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_076",
            "meeting_rooms_productiontrace",
            "O_LOG_N_INTERVALSWEEPLINE",
            "FinTechLedger_IntervalSweepLine",
            68,
            2,
            1.6,
            89.4,
            "IntervalSweepLineProductionTrace_meeting_rooms_Probe_076"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_077",
            "merge_intervals_baseline",
            "O_N_LINEAR_INTERVALSWEEPLINE",
            "EdgeSecurity_IntervalSweepLine",
            100,
            3,
            1.75,
            94.5,
            "IntervalSweepLineBaseline_merge_intervals_Probe_077"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_078",
            "skyline_heap_streamingload",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "CorePlatform_IntervalSweepLine",
            138,
            4,
            1.9,
            89.8,
            "IntervalSweepLineStreamingLoad_skyline_heap_Probe_078"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_079",
            "point_coverage_scaleout",
            "O_N_SQRT_N_INTERVALSWEEPLINE",
            "AutonomousML_IntervalSweepLine",
            180,
            5,
            2.05,
            83.9,
            "IntervalSweepLineScaleOut_point_coverage_Probe_079"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_080",
            "disjoint_events_latencybudget",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "StreamIngest_IntervalSweepLine",
            250,
            1,
            2.2,
            75.2,
            "IntervalSweepLineLatencyBudget_disjoint_events_Probe_080"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_081",
            "meeting_rooms_memoryceiling",
            "O_1_CONST_INTERVALSWEEPLINE",
            "FinTechLedger_IntervalSweepLine",
            80,
            2,
            1.0,
            93.8,
            "IntervalSweepLineMemoryCeiling_meeting_rooms_Probe_081"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_082",
            "merge_intervals_regressioncheck",
            "O_LOG_N_INTERVALSWEEPLINE",
            "EdgeSecurity_IntervalSweepLine",
            98,
            3,
            1.15,
            90.8,
            "IntervalSweepLineRegressionCheck_merge_intervals_Probe_082"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_083",
            "skyline_heap_zerodowntime",
            "O_N_LINEAR_INTERVALSWEEPLINE",
            "CorePlatform_IntervalSweepLine",
            130,
            4,
            1.3,
            86.1,
            "IntervalSweepLineZeroDowntime_skyline_heap_Probe_083"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_084",
            "point_coverage_staffreview",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "AutonomousML_IntervalSweepLine",
            168,
            5,
            1.45,
            91.2,
            "IntervalSweepLineStaffReview_point_coverage_Probe_084"
        ));
        return batch;
    }

    private static List<IntervalSweepLineScenarioSpec> loadPhaseFiveEntries() {
        List<IntervalSweepLineScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_085",
            "disjoint_events_regressioncheck",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "HyperScaleDB_IntervalSweepLine",
            190,
            1,
            1.6,
            78.0,
            "IntervalSweepLineRegressionCheck_disjoint_events_Probe_085"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_086",
            "meeting_rooms_zerodowntime",
            "O_1_CONST_INTERVALSWEEPLINE",
            "DevProductivity_IntervalSweepLine",
            20,
            2,
            1.75,
            96.0,
            "IntervalSweepLineZeroDowntime_meeting_rooms_Probe_086"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_087",
            "merge_intervals_staffreview",
            "O_LOG_N_INTERVALSWEEPLINE",
            "RealTimeAds_IntervalSweepLine",
            38,
            3,
            1.9,
            93.6,
            "IntervalSweepLineStaffReview_merge_intervals_Probe_087"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_088",
            "skyline_heap_edgeboundary",
            "O_N_LINEAR_INTERVALSWEEPLINE",
            "DistributedKV_IntervalSweepLine",
            70,
            4,
            2.05,
            88.9,
            "IntervalSweepLineEdgeBoundary_skyline_heap_Probe_088"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_089",
            "point_coverage_faultrecovery",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "CloudInfra_IntervalSweepLine",
            108,
            5,
            2.2,
            84.2,
            "IntervalSweepLineFaultRecovery_point_coverage_Probe_089"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_090",
            "disjoint_events_shardrebalance",
            "O_N_SQRT_N_INTERVALSWEEPLINE",
            "HyperScaleDB_IntervalSweepLine",
            150,
            1,
            1.0,
            78.3,
            "IntervalSweepLineShardRebalance_disjoint_events_Probe_090"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_091",
            "meeting_rooms_lockcontention",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "DevProductivity_IntervalSweepLine",
            220,
            2,
            1.15,
            79.4,
            "IntervalSweepLineLockContention_meeting_rooms_Probe_091"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_092",
            "merge_intervals_invariantaudit",
            "O_1_CONST_INTERVALSWEEPLINE",
            "RealTimeAds_IntervalSweepLine",
            50,
            3,
            1.3,
            96.0,
            "IntervalSweepLineInvariantAudit_merge_intervals_Probe_092"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_093",
            "skyline_heap_failoverdrill",
            "O_LOG_N_INTERVALSWEEPLINE",
            "DistributedKV_IntervalSweepLine",
            68,
            4,
            1.45,
            95.0,
            "IntervalSweepLineFailoverDrill_skyline_heap_Probe_093"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_094",
            "point_coverage_productiontrace",
            "O_N_LINEAR_INTERVALSWEEPLINE",
            "CloudInfra_IntervalSweepLine",
            100,
            5,
            1.6,
            90.3,
            "IntervalSweepLineProductionTrace_point_coverage_Probe_094"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_095",
            "disjoint_events_baseline",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "HyperScaleDB_IntervalSweepLine",
            138,
            1,
            1.75,
            85.6,
            "IntervalSweepLineBaseline_disjoint_events_Probe_095"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_096",
            "meeting_rooms_streamingload",
            "O_N_SQRT_N_INTERVALSWEEPLINE",
            "DevProductivity_IntervalSweepLine",
            180,
            2,
            1.9,
            79.7,
            "IntervalSweepLineStreamingLoad_meeting_rooms_Probe_096"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_097",
            "merge_intervals_scaleout",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "RealTimeAds_IntervalSweepLine",
            250,
            3,
            2.05,
            71.0,
            "IntervalSweepLineScaleOut_merge_intervals_Probe_097"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_098",
            "skyline_heap_latencybudget",
            "O_1_CONST_INTERVALSWEEPLINE",
            "DistributedKV_IntervalSweepLine",
            80,
            4,
            2.2,
            96.0,
            "IntervalSweepLineLatencyBudget_skyline_heap_Probe_098"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_099",
            "point_coverage_memoryceiling",
            "O_LOG_N_INTERVALSWEEPLINE",
            "CloudInfra_IntervalSweepLine",
            98,
            5,
            1.0,
            96.0,
            "IntervalSweepLineMemoryCeiling_point_coverage_Probe_099"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_100",
            "disjoint_events_regressioncheck",
            "O_N_LINEAR_INTERVALSWEEPLINE",
            "HyperScaleDB_IntervalSweepLine",
            130,
            1,
            1.15,
            91.7,
            "IntervalSweepLineRegressionCheck_disjoint_events_Probe_100"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_meeting_rooms_101",
            "meeting_rooms_zerodowntime",
            "O_N_LOG_N_INTERVALSWEEPLINE",
            "DevProductivity_IntervalSweepLine",
            168,
            2,
            1.3,
            87.0,
            "IntervalSweepLineZeroDowntime_meeting_rooms_Probe_101"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_merge_intervals_102",
            "merge_intervals_staffreview",
            "O_N_SQRT_N_INTERVALSWEEPLINE",
            "RealTimeAds_IntervalSweepLine",
            125,
            3,
            1.45,
            81.1,
            "IntervalSweepLineStaffReview_merge_intervals_Probe_102"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_skyline_heap_103",
            "skyline_heap_edgeboundary",
            "O_N_2_QUAD_INTERVALSWEEPLINE",
            "DistributedKV_IntervalSweepLine",
            195,
            4,
            1.6,
            72.4,
            "IntervalSweepLineEdgeBoundary_skyline_heap_Probe_103"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_point_coverage_104",
            "point_coverage_faultrecovery",
            "O_1_CONST_INTERVALSWEEPLINE",
            "CloudInfra_IntervalSweepLine",
            25,
            5,
            1.75,
            91.0,
            "IntervalSweepLineFaultRecovery_point_coverage_Probe_104"
        ));
        batch.add(new IntervalSweepLineScenarioSpec(
            "interval_sweep_line_disjoint_events_105",
            "disjoint_events_shardrebalance",
            "O_LOG_N_INTERVALSWEEPLINE",
            "HyperScaleDB_IntervalSweepLine",
            43,
            1,
            1.9,
            96.0,
            "IntervalSweepLineShardRebalance_disjoint_events_Probe_105"
        ));
        return batch;
    }

    public double computeIntervalSweepLineMeetingRoomsMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for IntervalSweepLine.meeting_rooms");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeIntervalSweepLineMergeIntervalsMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for IntervalSweepLine.merge_intervals");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeIntervalSweepLineSkylineHeapMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for IntervalSweepLine.skyline_heap");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeIntervalSweepLinePointCoverageMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for IntervalSweepLine.point_coverage");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeIntervalSweepLineDisjointEventsMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for IntervalSweepLine.disjoint_events");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
