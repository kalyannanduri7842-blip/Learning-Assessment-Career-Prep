package com.skillforge.curriculum.codingsandbox;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TestcaseVisualizerCurriculumModule {

    public record TestcaseVisualizerScenarioSpec(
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

    public record TestcaseVisualizerEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<TestcaseVisualizerScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, TestcaseVisualizerScenarioSpec> registryIndex = new LinkedHashMap<>();

    public TestcaseVisualizerCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<TestcaseVisualizerScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public TestcaseVisualizerEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<TestcaseVisualizerScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new TestcaseVisualizerEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<TestcaseVisualizerScenarioSpec> loadPhaseOneEntries() {
        List<TestcaseVisualizerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_001",
            "graph_dag_layout_edgeboundary",
            "O_LOG_N_TESTCASEVISUALIZER",
            "CloudInfra_TestcaseVisualizer",
            33,
            2,
            1.15,
            96.0,
            "TestcaseVisualizerEdgeBoundary_graph_dag_layout_Probe_001"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_002",
            "dp_table_heatmap_faultrecovery",
            "O_N_LINEAR_TESTCASEVISUALIZER",
            "HyperScaleDB_TestcaseVisualizer",
            65,
            3,
            1.3,
            91.7,
            "TestcaseVisualizerFaultRecovery_dp_table_heatmap_Probe_002"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_003",
            "recursion_call_tree_shardrebalance",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "DevProductivity_TestcaseVisualizer",
            103,
            4,
            1.45,
            87.0,
            "TestcaseVisualizerShardRebalance_recursion_call_tree_Probe_003"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_004",
            "pointer_step_scrub_lockcontention",
            "O_N_SQRT_N_TESTCASEVISUALIZER",
            "RealTimeAds_TestcaseVisualizer",
            145,
            5,
            1.6,
            81.1,
            "TestcaseVisualizerLockContention_pointer_step_scrub_Probe_004"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_005",
            "diff_mismatch_hl_invariantaudit",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "DistributedKV_TestcaseVisualizer",
            215,
            1,
            1.75,
            72.4,
            "TestcaseVisualizerInvariantAudit_diff_mismatch_hl_Probe_005"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_006",
            "graph_dag_layout_failoverdrill",
            "O_1_CONST_TESTCASEVISUALIZER",
            "CloudInfra_TestcaseVisualizer",
            45,
            2,
            1.9,
            91.0,
            "TestcaseVisualizerFailoverDrill_graph_dag_layout_Probe_006"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_007",
            "dp_table_heatmap_productiontrace",
            "O_LOG_N_TESTCASEVISUALIZER",
            "HyperScaleDB_TestcaseVisualizer",
            63,
            3,
            2.05,
            96.0,
            "TestcaseVisualizerProductionTrace_dp_table_heatmap_Probe_007"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_008",
            "recursion_call_tree_baseline",
            "O_N_LINEAR_TESTCASEVISUALIZER",
            "DevProductivity_TestcaseVisualizer",
            95,
            4,
            2.2,
            93.1,
            "TestcaseVisualizerBaseline_recursion_call_tree_Probe_008"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_009",
            "pointer_step_scrub_streamingload",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "RealTimeAds_TestcaseVisualizer",
            133,
            5,
            1.0,
            88.4,
            "TestcaseVisualizerStreamingLoad_pointer_step_scrub_Probe_009"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_010",
            "diff_mismatch_hl_scaleout",
            "O_N_SQRT_N_TESTCASEVISUALIZER",
            "DistributedKV_TestcaseVisualizer",
            175,
            1,
            1.15,
            82.5,
            "TestcaseVisualizerScaleOut_diff_mismatch_hl_Probe_010"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_011",
            "graph_dag_layout_latencybudget",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "CloudInfra_TestcaseVisualizer",
            245,
            2,
            1.3,
            73.8,
            "TestcaseVisualizerLatencyBudget_graph_dag_layout_Probe_011"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_012",
            "dp_table_heatmap_memoryceiling",
            "O_1_CONST_TESTCASEVISUALIZER",
            "HyperScaleDB_TestcaseVisualizer",
            75,
            3,
            1.45,
            92.4,
            "TestcaseVisualizerMemoryCeiling_dp_table_heatmap_Probe_012"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_013",
            "recursion_call_tree_regressioncheck",
            "O_LOG_N_TESTCASEVISUALIZER",
            "DevProductivity_TestcaseVisualizer",
            93,
            4,
            1.6,
            89.4,
            "TestcaseVisualizerRegressionCheck_recursion_call_tree_Probe_013"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_014",
            "pointer_step_scrub_zerodowntime",
            "O_N_LINEAR_TESTCASEVISUALIZER",
            "RealTimeAds_TestcaseVisualizer",
            125,
            5,
            1.75,
            94.5,
            "TestcaseVisualizerZeroDowntime_pointer_step_scrub_Probe_014"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_015",
            "diff_mismatch_hl_staffreview",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "DistributedKV_TestcaseVisualizer",
            163,
            1,
            1.9,
            89.8,
            "TestcaseVisualizerStaffReview_diff_mismatch_hl_Probe_015"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_016",
            "graph_dag_layout_edgeboundary",
            "O_N_SQRT_N_TESTCASEVISUALIZER",
            "CloudInfra_TestcaseVisualizer",
            205,
            2,
            2.05,
            83.9,
            "TestcaseVisualizerEdgeBoundary_graph_dag_layout_Probe_016"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_017",
            "dp_table_heatmap_faultrecovery",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "HyperScaleDB_TestcaseVisualizer",
            190,
            3,
            2.2,
            75.2,
            "TestcaseVisualizerFaultRecovery_dp_table_heatmap_Probe_017"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_018",
            "recursion_call_tree_shardrebalance",
            "O_1_CONST_TESTCASEVISUALIZER",
            "DevProductivity_TestcaseVisualizer",
            20,
            4,
            1.0,
            93.8,
            "TestcaseVisualizerShardRebalance_recursion_call_tree_Probe_018"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_019",
            "pointer_step_scrub_lockcontention",
            "O_LOG_N_TESTCASEVISUALIZER",
            "RealTimeAds_TestcaseVisualizer",
            38,
            5,
            1.15,
            90.8,
            "TestcaseVisualizerLockContention_pointer_step_scrub_Probe_019"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_020",
            "diff_mismatch_hl_invariantaudit",
            "O_N_LINEAR_TESTCASEVISUALIZER",
            "DistributedKV_TestcaseVisualizer",
            70,
            1,
            1.3,
            86.1,
            "TestcaseVisualizerInvariantAudit_diff_mismatch_hl_Probe_020"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_021",
            "graph_dag_layout_failoverdrill",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "CloudInfra_TestcaseVisualizer",
            108,
            2,
            1.45,
            91.2,
            "TestcaseVisualizerFailoverDrill_graph_dag_layout_Probe_021"
        ));
        return batch;
    }

    private static List<TestcaseVisualizerScenarioSpec> loadPhaseTwoEntries() {
        List<TestcaseVisualizerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_022",
            "dp_table_heatmap_lockcontention",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "FinTechLedger_TestcaseVisualizer",
            215,
            3,
            1.6,
            78.0,
            "TestcaseVisualizerLockContention_dp_table_heatmap_Probe_022"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_023",
            "recursion_call_tree_invariantaudit",
            "O_1_CONST_TESTCASEVISUALIZER",
            "EdgeSecurity_TestcaseVisualizer",
            45,
            4,
            1.75,
            96.0,
            "TestcaseVisualizerInvariantAudit_recursion_call_tree_Probe_023"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_024",
            "pointer_step_scrub_failoverdrill",
            "O_LOG_N_TESTCASEVISUALIZER",
            "CorePlatform_TestcaseVisualizer",
            63,
            5,
            1.9,
            93.6,
            "TestcaseVisualizerFailoverDrill_pointer_step_scrub_Probe_024"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_025",
            "diff_mismatch_hl_productiontrace",
            "O_N_LINEAR_TESTCASEVISUALIZER",
            "AutonomousML_TestcaseVisualizer",
            95,
            1,
            2.05,
            88.9,
            "TestcaseVisualizerProductionTrace_diff_mismatch_hl_Probe_025"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_026",
            "graph_dag_layout_baseline",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "StreamIngest_TestcaseVisualizer",
            133,
            2,
            2.2,
            84.2,
            "TestcaseVisualizerBaseline_graph_dag_layout_Probe_026"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_027",
            "dp_table_heatmap_streamingload",
            "O_N_SQRT_N_TESTCASEVISUALIZER",
            "FinTechLedger_TestcaseVisualizer",
            175,
            3,
            1.0,
            78.3,
            "TestcaseVisualizerStreamingLoad_dp_table_heatmap_Probe_027"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_028",
            "recursion_call_tree_scaleout",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "EdgeSecurity_TestcaseVisualizer",
            245,
            4,
            1.15,
            79.4,
            "TestcaseVisualizerScaleOut_recursion_call_tree_Probe_028"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_029",
            "pointer_step_scrub_latencybudget",
            "O_1_CONST_TESTCASEVISUALIZER",
            "CorePlatform_TestcaseVisualizer",
            75,
            5,
            1.3,
            96.0,
            "TestcaseVisualizerLatencyBudget_pointer_step_scrub_Probe_029"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_030",
            "diff_mismatch_hl_memoryceiling",
            "O_LOG_N_TESTCASEVISUALIZER",
            "AutonomousML_TestcaseVisualizer",
            93,
            1,
            1.45,
            95.0,
            "TestcaseVisualizerMemoryCeiling_diff_mismatch_hl_Probe_030"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_031",
            "graph_dag_layout_regressioncheck",
            "O_N_LINEAR_TESTCASEVISUALIZER",
            "StreamIngest_TestcaseVisualizer",
            125,
            2,
            1.6,
            90.3,
            "TestcaseVisualizerRegressionCheck_graph_dag_layout_Probe_031"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_032",
            "dp_table_heatmap_zerodowntime",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "FinTechLedger_TestcaseVisualizer",
            163,
            3,
            1.75,
            85.6,
            "TestcaseVisualizerZeroDowntime_dp_table_heatmap_Probe_032"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_033",
            "recursion_call_tree_staffreview",
            "O_N_SQRT_N_TESTCASEVISUALIZER",
            "EdgeSecurity_TestcaseVisualizer",
            205,
            4,
            1.9,
            79.7,
            "TestcaseVisualizerStaffReview_recursion_call_tree_Probe_033"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_034",
            "pointer_step_scrub_edgeboundary",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "CorePlatform_TestcaseVisualizer",
            190,
            5,
            2.05,
            71.0,
            "TestcaseVisualizerEdgeBoundary_pointer_step_scrub_Probe_034"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_035",
            "diff_mismatch_hl_faultrecovery",
            "O_1_CONST_TESTCASEVISUALIZER",
            "AutonomousML_TestcaseVisualizer",
            20,
            1,
            2.2,
            96.0,
            "TestcaseVisualizerFaultRecovery_diff_mismatch_hl_Probe_035"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_036",
            "graph_dag_layout_shardrebalance",
            "O_LOG_N_TESTCASEVISUALIZER",
            "StreamIngest_TestcaseVisualizer",
            38,
            2,
            1.0,
            96.0,
            "TestcaseVisualizerShardRebalance_graph_dag_layout_Probe_036"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_037",
            "dp_table_heatmap_lockcontention",
            "O_N_LINEAR_TESTCASEVISUALIZER",
            "FinTechLedger_TestcaseVisualizer",
            70,
            3,
            1.15,
            91.7,
            "TestcaseVisualizerLockContention_dp_table_heatmap_Probe_037"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_038",
            "recursion_call_tree_invariantaudit",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "EdgeSecurity_TestcaseVisualizer",
            108,
            4,
            1.3,
            87.0,
            "TestcaseVisualizerInvariantAudit_recursion_call_tree_Probe_038"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_039",
            "pointer_step_scrub_failoverdrill",
            "O_N_SQRT_N_TESTCASEVISUALIZER",
            "CorePlatform_TestcaseVisualizer",
            150,
            5,
            1.45,
            81.1,
            "TestcaseVisualizerFailoverDrill_pointer_step_scrub_Probe_039"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_040",
            "diff_mismatch_hl_productiontrace",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "AutonomousML_TestcaseVisualizer",
            220,
            1,
            1.6,
            72.4,
            "TestcaseVisualizerProductionTrace_diff_mismatch_hl_Probe_040"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_041",
            "graph_dag_layout_baseline",
            "O_1_CONST_TESTCASEVISUALIZER",
            "StreamIngest_TestcaseVisualizer",
            50,
            2,
            1.75,
            91.0,
            "TestcaseVisualizerBaseline_graph_dag_layout_Probe_041"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_042",
            "dp_table_heatmap_streamingload",
            "O_LOG_N_TESTCASEVISUALIZER",
            "FinTechLedger_TestcaseVisualizer",
            68,
            3,
            1.9,
            96.0,
            "TestcaseVisualizerStreamingLoad_dp_table_heatmap_Probe_042"
        ));
        return batch;
    }

    private static List<TestcaseVisualizerScenarioSpec> loadPhaseThreeEntries() {
        List<TestcaseVisualizerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_043",
            "recursion_call_tree_productiontrace",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "RealTimeAds_TestcaseVisualizer",
            133,
            4,
            2.05,
            89.8,
            "TestcaseVisualizerProductionTrace_recursion_call_tree_Probe_043"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_044",
            "pointer_step_scrub_baseline",
            "O_N_SQRT_N_TESTCASEVISUALIZER",
            "DistributedKV_TestcaseVisualizer",
            175,
            5,
            2.2,
            83.9,
            "TestcaseVisualizerBaseline_pointer_step_scrub_Probe_044"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_045",
            "diff_mismatch_hl_streamingload",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "CloudInfra_TestcaseVisualizer",
            245,
            1,
            1.0,
            75.2,
            "TestcaseVisualizerStreamingLoad_diff_mismatch_hl_Probe_045"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_046",
            "graph_dag_layout_scaleout",
            "O_1_CONST_TESTCASEVISUALIZER",
            "HyperScaleDB_TestcaseVisualizer",
            75,
            2,
            1.15,
            93.8,
            "TestcaseVisualizerScaleOut_graph_dag_layout_Probe_046"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_047",
            "dp_table_heatmap_latencybudget",
            "O_LOG_N_TESTCASEVISUALIZER",
            "DevProductivity_TestcaseVisualizer",
            93,
            3,
            1.3,
            90.8,
            "TestcaseVisualizerLatencyBudget_dp_table_heatmap_Probe_047"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_048",
            "recursion_call_tree_memoryceiling",
            "O_N_LINEAR_TESTCASEVISUALIZER",
            "RealTimeAds_TestcaseVisualizer",
            125,
            4,
            1.45,
            86.1,
            "TestcaseVisualizerMemoryCeiling_recursion_call_tree_Probe_048"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_049",
            "pointer_step_scrub_regressioncheck",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "DistributedKV_TestcaseVisualizer",
            163,
            5,
            1.6,
            91.2,
            "TestcaseVisualizerRegressionCheck_pointer_step_scrub_Probe_049"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_050",
            "diff_mismatch_hl_zerodowntime",
            "O_N_SQRT_N_TESTCASEVISUALIZER",
            "CloudInfra_TestcaseVisualizer",
            205,
            1,
            1.75,
            85.3,
            "TestcaseVisualizerZeroDowntime_diff_mismatch_hl_Probe_050"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_051",
            "graph_dag_layout_staffreview",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "HyperScaleDB_TestcaseVisualizer",
            190,
            2,
            1.9,
            76.6,
            "TestcaseVisualizerStaffReview_graph_dag_layout_Probe_051"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_052",
            "dp_table_heatmap_edgeboundary",
            "O_1_CONST_TESTCASEVISUALIZER",
            "DevProductivity_TestcaseVisualizer",
            20,
            3,
            2.05,
            95.2,
            "TestcaseVisualizerEdgeBoundary_dp_table_heatmap_Probe_052"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_053",
            "recursion_call_tree_faultrecovery",
            "O_LOG_N_TESTCASEVISUALIZER",
            "RealTimeAds_TestcaseVisualizer",
            38,
            4,
            2.2,
            92.2,
            "TestcaseVisualizerFaultRecovery_recursion_call_tree_Probe_053"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_054",
            "pointer_step_scrub_shardrebalance",
            "O_N_LINEAR_TESTCASEVISUALIZER",
            "DistributedKV_TestcaseVisualizer",
            70,
            5,
            1.0,
            87.5,
            "TestcaseVisualizerShardRebalance_pointer_step_scrub_Probe_054"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_055",
            "diff_mismatch_hl_lockcontention",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "CloudInfra_TestcaseVisualizer",
            108,
            1,
            1.15,
            82.8,
            "TestcaseVisualizerLockContention_diff_mismatch_hl_Probe_055"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_056",
            "graph_dag_layout_invariantaudit",
            "O_N_SQRT_N_TESTCASEVISUALIZER",
            "HyperScaleDB_TestcaseVisualizer",
            150,
            2,
            1.3,
            86.7,
            "TestcaseVisualizerInvariantAudit_graph_dag_layout_Probe_056"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_057",
            "dp_table_heatmap_failoverdrill",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "DevProductivity_TestcaseVisualizer",
            220,
            3,
            1.45,
            78.0,
            "TestcaseVisualizerFailoverDrill_dp_table_heatmap_Probe_057"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_058",
            "recursion_call_tree_productiontrace",
            "O_1_CONST_TESTCASEVISUALIZER",
            "RealTimeAds_TestcaseVisualizer",
            50,
            4,
            1.6,
            96.0,
            "TestcaseVisualizerProductionTrace_recursion_call_tree_Probe_058"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_059",
            "pointer_step_scrub_baseline",
            "O_LOG_N_TESTCASEVISUALIZER",
            "DistributedKV_TestcaseVisualizer",
            68,
            5,
            1.75,
            93.6,
            "TestcaseVisualizerBaseline_pointer_step_scrub_Probe_059"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_060",
            "diff_mismatch_hl_streamingload",
            "O_N_LINEAR_TESTCASEVISUALIZER",
            "CloudInfra_TestcaseVisualizer",
            100,
            1,
            1.9,
            88.9,
            "TestcaseVisualizerStreamingLoad_diff_mismatch_hl_Probe_060"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_061",
            "graph_dag_layout_scaleout",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "HyperScaleDB_TestcaseVisualizer",
            138,
            2,
            2.05,
            84.2,
            "TestcaseVisualizerScaleOut_graph_dag_layout_Probe_061"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_062",
            "dp_table_heatmap_latencybudget",
            "O_N_SQRT_N_TESTCASEVISUALIZER",
            "DevProductivity_TestcaseVisualizer",
            180,
            3,
            2.2,
            78.3,
            "TestcaseVisualizerLatencyBudget_dp_table_heatmap_Probe_062"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_063",
            "recursion_call_tree_memoryceiling",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "RealTimeAds_TestcaseVisualizer",
            250,
            4,
            1.0,
            79.4,
            "TestcaseVisualizerMemoryCeiling_recursion_call_tree_Probe_063"
        ));
        return batch;
    }

    private static List<TestcaseVisualizerScenarioSpec> loadPhaseFourEntries() {
        List<TestcaseVisualizerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_064",
            "pointer_step_scrub_scaleout",
            "O_LOG_N_TESTCASEVISUALIZER",
            "AutonomousML_TestcaseVisualizer",
            93,
            5,
            1.15,
            96.0,
            "TestcaseVisualizerScaleOut_pointer_step_scrub_Probe_064"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_065",
            "diff_mismatch_hl_latencybudget",
            "O_N_LINEAR_TESTCASEVISUALIZER",
            "StreamIngest_TestcaseVisualizer",
            125,
            1,
            1.3,
            91.7,
            "TestcaseVisualizerLatencyBudget_diff_mismatch_hl_Probe_065"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_066",
            "graph_dag_layout_memoryceiling",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "FinTechLedger_TestcaseVisualizer",
            163,
            2,
            1.45,
            87.0,
            "TestcaseVisualizerMemoryCeiling_graph_dag_layout_Probe_066"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_067",
            "dp_table_heatmap_regressioncheck",
            "O_N_SQRT_N_TESTCASEVISUALIZER",
            "EdgeSecurity_TestcaseVisualizer",
            205,
            3,
            1.6,
            81.1,
            "TestcaseVisualizerRegressionCheck_dp_table_heatmap_Probe_067"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_068",
            "recursion_call_tree_zerodowntime",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "CorePlatform_TestcaseVisualizer",
            190,
            4,
            1.75,
            72.4,
            "TestcaseVisualizerZeroDowntime_recursion_call_tree_Probe_068"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_069",
            "pointer_step_scrub_staffreview",
            "O_1_CONST_TESTCASEVISUALIZER",
            "AutonomousML_TestcaseVisualizer",
            20,
            5,
            1.9,
            91.0,
            "TestcaseVisualizerStaffReview_pointer_step_scrub_Probe_069"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_070",
            "diff_mismatch_hl_edgeboundary",
            "O_LOG_N_TESTCASEVISUALIZER",
            "StreamIngest_TestcaseVisualizer",
            38,
            1,
            2.05,
            96.0,
            "TestcaseVisualizerEdgeBoundary_diff_mismatch_hl_Probe_070"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_071",
            "graph_dag_layout_faultrecovery",
            "O_N_LINEAR_TESTCASEVISUALIZER",
            "FinTechLedger_TestcaseVisualizer",
            70,
            2,
            2.2,
            93.1,
            "TestcaseVisualizerFaultRecovery_graph_dag_layout_Probe_071"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_072",
            "dp_table_heatmap_shardrebalance",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "EdgeSecurity_TestcaseVisualizer",
            108,
            3,
            1.0,
            88.4,
            "TestcaseVisualizerShardRebalance_dp_table_heatmap_Probe_072"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_073",
            "recursion_call_tree_lockcontention",
            "O_N_SQRT_N_TESTCASEVISUALIZER",
            "CorePlatform_TestcaseVisualizer",
            150,
            4,
            1.15,
            82.5,
            "TestcaseVisualizerLockContention_recursion_call_tree_Probe_073"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_074",
            "pointer_step_scrub_invariantaudit",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "AutonomousML_TestcaseVisualizer",
            220,
            5,
            1.3,
            73.8,
            "TestcaseVisualizerInvariantAudit_pointer_step_scrub_Probe_074"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_075",
            "diff_mismatch_hl_failoverdrill",
            "O_1_CONST_TESTCASEVISUALIZER",
            "StreamIngest_TestcaseVisualizer",
            50,
            1,
            1.45,
            92.4,
            "TestcaseVisualizerFailoverDrill_diff_mismatch_hl_Probe_075"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_076",
            "graph_dag_layout_productiontrace",
            "O_LOG_N_TESTCASEVISUALIZER",
            "FinTechLedger_TestcaseVisualizer",
            68,
            2,
            1.6,
            89.4,
            "TestcaseVisualizerProductionTrace_graph_dag_layout_Probe_076"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_077",
            "dp_table_heatmap_baseline",
            "O_N_LINEAR_TESTCASEVISUALIZER",
            "EdgeSecurity_TestcaseVisualizer",
            100,
            3,
            1.75,
            94.5,
            "TestcaseVisualizerBaseline_dp_table_heatmap_Probe_077"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_078",
            "recursion_call_tree_streamingload",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "CorePlatform_TestcaseVisualizer",
            138,
            4,
            1.9,
            89.8,
            "TestcaseVisualizerStreamingLoad_recursion_call_tree_Probe_078"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_079",
            "pointer_step_scrub_scaleout",
            "O_N_SQRT_N_TESTCASEVISUALIZER",
            "AutonomousML_TestcaseVisualizer",
            180,
            5,
            2.05,
            83.9,
            "TestcaseVisualizerScaleOut_pointer_step_scrub_Probe_079"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_080",
            "diff_mismatch_hl_latencybudget",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "StreamIngest_TestcaseVisualizer",
            250,
            1,
            2.2,
            75.2,
            "TestcaseVisualizerLatencyBudget_diff_mismatch_hl_Probe_080"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_081",
            "graph_dag_layout_memoryceiling",
            "O_1_CONST_TESTCASEVISUALIZER",
            "FinTechLedger_TestcaseVisualizer",
            80,
            2,
            1.0,
            93.8,
            "TestcaseVisualizerMemoryCeiling_graph_dag_layout_Probe_081"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_082",
            "dp_table_heatmap_regressioncheck",
            "O_LOG_N_TESTCASEVISUALIZER",
            "EdgeSecurity_TestcaseVisualizer",
            98,
            3,
            1.15,
            90.8,
            "TestcaseVisualizerRegressionCheck_dp_table_heatmap_Probe_082"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_083",
            "recursion_call_tree_zerodowntime",
            "O_N_LINEAR_TESTCASEVISUALIZER",
            "CorePlatform_TestcaseVisualizer",
            130,
            4,
            1.3,
            86.1,
            "TestcaseVisualizerZeroDowntime_recursion_call_tree_Probe_083"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_084",
            "pointer_step_scrub_staffreview",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "AutonomousML_TestcaseVisualizer",
            168,
            5,
            1.45,
            91.2,
            "TestcaseVisualizerStaffReview_pointer_step_scrub_Probe_084"
        ));
        return batch;
    }

    private static List<TestcaseVisualizerScenarioSpec> loadPhaseFiveEntries() {
        List<TestcaseVisualizerScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_085",
            "diff_mismatch_hl_regressioncheck",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "HyperScaleDB_TestcaseVisualizer",
            190,
            1,
            1.6,
            78.0,
            "TestcaseVisualizerRegressionCheck_diff_mismatch_hl_Probe_085"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_086",
            "graph_dag_layout_zerodowntime",
            "O_1_CONST_TESTCASEVISUALIZER",
            "DevProductivity_TestcaseVisualizer",
            20,
            2,
            1.75,
            96.0,
            "TestcaseVisualizerZeroDowntime_graph_dag_layout_Probe_086"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_087",
            "dp_table_heatmap_staffreview",
            "O_LOG_N_TESTCASEVISUALIZER",
            "RealTimeAds_TestcaseVisualizer",
            38,
            3,
            1.9,
            93.6,
            "TestcaseVisualizerStaffReview_dp_table_heatmap_Probe_087"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_088",
            "recursion_call_tree_edgeboundary",
            "O_N_LINEAR_TESTCASEVISUALIZER",
            "DistributedKV_TestcaseVisualizer",
            70,
            4,
            2.05,
            88.9,
            "TestcaseVisualizerEdgeBoundary_recursion_call_tree_Probe_088"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_089",
            "pointer_step_scrub_faultrecovery",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "CloudInfra_TestcaseVisualizer",
            108,
            5,
            2.2,
            84.2,
            "TestcaseVisualizerFaultRecovery_pointer_step_scrub_Probe_089"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_090",
            "diff_mismatch_hl_shardrebalance",
            "O_N_SQRT_N_TESTCASEVISUALIZER",
            "HyperScaleDB_TestcaseVisualizer",
            150,
            1,
            1.0,
            78.3,
            "TestcaseVisualizerShardRebalance_diff_mismatch_hl_Probe_090"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_091",
            "graph_dag_layout_lockcontention",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "DevProductivity_TestcaseVisualizer",
            220,
            2,
            1.15,
            79.4,
            "TestcaseVisualizerLockContention_graph_dag_layout_Probe_091"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_092",
            "dp_table_heatmap_invariantaudit",
            "O_1_CONST_TESTCASEVISUALIZER",
            "RealTimeAds_TestcaseVisualizer",
            50,
            3,
            1.3,
            96.0,
            "TestcaseVisualizerInvariantAudit_dp_table_heatmap_Probe_092"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_093",
            "recursion_call_tree_failoverdrill",
            "O_LOG_N_TESTCASEVISUALIZER",
            "DistributedKV_TestcaseVisualizer",
            68,
            4,
            1.45,
            95.0,
            "TestcaseVisualizerFailoverDrill_recursion_call_tree_Probe_093"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_094",
            "pointer_step_scrub_productiontrace",
            "O_N_LINEAR_TESTCASEVISUALIZER",
            "CloudInfra_TestcaseVisualizer",
            100,
            5,
            1.6,
            90.3,
            "TestcaseVisualizerProductionTrace_pointer_step_scrub_Probe_094"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_095",
            "diff_mismatch_hl_baseline",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "HyperScaleDB_TestcaseVisualizer",
            138,
            1,
            1.75,
            85.6,
            "TestcaseVisualizerBaseline_diff_mismatch_hl_Probe_095"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_096",
            "graph_dag_layout_streamingload",
            "O_N_SQRT_N_TESTCASEVISUALIZER",
            "DevProductivity_TestcaseVisualizer",
            180,
            2,
            1.9,
            79.7,
            "TestcaseVisualizerStreamingLoad_graph_dag_layout_Probe_096"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_097",
            "dp_table_heatmap_scaleout",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "RealTimeAds_TestcaseVisualizer",
            250,
            3,
            2.05,
            71.0,
            "TestcaseVisualizerScaleOut_dp_table_heatmap_Probe_097"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_098",
            "recursion_call_tree_latencybudget",
            "O_1_CONST_TESTCASEVISUALIZER",
            "DistributedKV_TestcaseVisualizer",
            80,
            4,
            2.2,
            96.0,
            "TestcaseVisualizerLatencyBudget_recursion_call_tree_Probe_098"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_099",
            "pointer_step_scrub_memoryceiling",
            "O_LOG_N_TESTCASEVISUALIZER",
            "CloudInfra_TestcaseVisualizer",
            98,
            5,
            1.0,
            96.0,
            "TestcaseVisualizerMemoryCeiling_pointer_step_scrub_Probe_099"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_100",
            "diff_mismatch_hl_regressioncheck",
            "O_N_LINEAR_TESTCASEVISUALIZER",
            "HyperScaleDB_TestcaseVisualizer",
            130,
            1,
            1.15,
            91.7,
            "TestcaseVisualizerRegressionCheck_diff_mismatch_hl_Probe_100"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_graph_dag_layout_101",
            "graph_dag_layout_zerodowntime",
            "O_N_LOG_N_TESTCASEVISUALIZER",
            "DevProductivity_TestcaseVisualizer",
            168,
            2,
            1.3,
            87.0,
            "TestcaseVisualizerZeroDowntime_graph_dag_layout_Probe_101"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_dp_table_heatmap_102",
            "dp_table_heatmap_staffreview",
            "O_N_SQRT_N_TESTCASEVISUALIZER",
            "RealTimeAds_TestcaseVisualizer",
            125,
            3,
            1.45,
            81.1,
            "TestcaseVisualizerStaffReview_dp_table_heatmap_Probe_102"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_recursion_call_tree_103",
            "recursion_call_tree_edgeboundary",
            "O_N_2_QUAD_TESTCASEVISUALIZER",
            "DistributedKV_TestcaseVisualizer",
            195,
            4,
            1.6,
            72.4,
            "TestcaseVisualizerEdgeBoundary_recursion_call_tree_Probe_103"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_pointer_step_scrub_104",
            "pointer_step_scrub_faultrecovery",
            "O_1_CONST_TESTCASEVISUALIZER",
            "CloudInfra_TestcaseVisualizer",
            25,
            5,
            1.75,
            91.0,
            "TestcaseVisualizerFaultRecovery_pointer_step_scrub_Probe_104"
        ));
        batch.add(new TestcaseVisualizerScenarioSpec(
            "testcase_visualizer_diff_mismatch_hl_105",
            "diff_mismatch_hl_shardrebalance",
            "O_LOG_N_TESTCASEVISUALIZER",
            "HyperScaleDB_TestcaseVisualizer",
            43,
            1,
            1.9,
            96.0,
            "TestcaseVisualizerShardRebalance_diff_mismatch_hl_Probe_105"
        ));
        return batch;
    }

    public double computeTestcaseVisualizerGraphDagLayoutMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TestcaseVisualizer.graph_dag_layout");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTestcaseVisualizerDpTableHeatmapMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TestcaseVisualizer.dp_table_heatmap");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTestcaseVisualizerRecursionCallTreeMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TestcaseVisualizer.recursion_call_tree");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTestcaseVisualizerPointerStepScrubMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TestcaseVisualizer.pointer_step_scrub");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeTestcaseVisualizerDiffMismatchHlMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for TestcaseVisualizer.diff_mismatch_hl");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
