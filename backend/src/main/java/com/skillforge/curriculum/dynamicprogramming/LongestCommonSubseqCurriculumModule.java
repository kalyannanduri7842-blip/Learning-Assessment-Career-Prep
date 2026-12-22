package com.skillforge.curriculum.dynamicprogramming;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class LongestCommonSubseqCurriculumModule {

    public record LongestCommonSubseqScenarioSpec(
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

    public record LongestCommonSubseqEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<LongestCommonSubseqScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, LongestCommonSubseqScenarioSpec> registryIndex = new LinkedHashMap<>();

    public LongestCommonSubseqCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<LongestCommonSubseqScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public LongestCommonSubseqEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<LongestCommonSubseqScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new LongestCommonSubseqEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<LongestCommonSubseqScenarioSpec> loadPhaseOneEntries() {
        List<LongestCommonSubseqScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_001",
            "edit_distance_edgeboundary",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "CloudInfra_LongestCommonSubseq",
            33,
            2,
            1.15,
            96.0,
            "LongestCommonSubseqEdgeBoundary_edit_distance_Probe_001"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_002",
            "lcs_table_faultrecovery",
            "O_N_LINEAR_LONGESTCOMMONSUBSEQ",
            "HyperScaleDB_LongestCommonSubseq",
            65,
            3,
            1.3,
            91.7,
            "LongestCommonSubseqFaultRecovery_lcs_table_Probe_002"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_003",
            "string_diff_shardrebalance",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "DevProductivity_LongestCommonSubseq",
            103,
            4,
            1.45,
            87.0,
            "LongestCommonSubseqShardRebalance_string_diff_Probe_003"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_004",
            "alignment_cost_lockcontention",
            "O_N_SQRT_N_LONGESTCOMMONSUBSEQ",
            "RealTimeAds_LongestCommonSubseq",
            145,
            5,
            1.6,
            81.1,
            "LongestCommonSubseqLockContention_alignment_cost_Probe_004"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_005",
            "palindromic_subseq_invariantaudit",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "DistributedKV_LongestCommonSubseq",
            215,
            1,
            1.75,
            72.4,
            "LongestCommonSubseqInvariantAudit_palindromic_subseq_Probe_005"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_006",
            "edit_distance_failoverdrill",
            "O_1_CONST_LONGESTCOMMONSUBSEQ",
            "CloudInfra_LongestCommonSubseq",
            45,
            2,
            1.9,
            91.0,
            "LongestCommonSubseqFailoverDrill_edit_distance_Probe_006"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_007",
            "lcs_table_productiontrace",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "HyperScaleDB_LongestCommonSubseq",
            63,
            3,
            2.05,
            96.0,
            "LongestCommonSubseqProductionTrace_lcs_table_Probe_007"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_008",
            "string_diff_baseline",
            "O_N_LINEAR_LONGESTCOMMONSUBSEQ",
            "DevProductivity_LongestCommonSubseq",
            95,
            4,
            2.2,
            93.1,
            "LongestCommonSubseqBaseline_string_diff_Probe_008"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_009",
            "alignment_cost_streamingload",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "RealTimeAds_LongestCommonSubseq",
            133,
            5,
            1.0,
            88.4,
            "LongestCommonSubseqStreamingLoad_alignment_cost_Probe_009"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_010",
            "palindromic_subseq_scaleout",
            "O_N_SQRT_N_LONGESTCOMMONSUBSEQ",
            "DistributedKV_LongestCommonSubseq",
            175,
            1,
            1.15,
            82.5,
            "LongestCommonSubseqScaleOut_palindromic_subseq_Probe_010"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_011",
            "edit_distance_latencybudget",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "CloudInfra_LongestCommonSubseq",
            245,
            2,
            1.3,
            73.8,
            "LongestCommonSubseqLatencyBudget_edit_distance_Probe_011"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_012",
            "lcs_table_memoryceiling",
            "O_1_CONST_LONGESTCOMMONSUBSEQ",
            "HyperScaleDB_LongestCommonSubseq",
            75,
            3,
            1.45,
            92.4,
            "LongestCommonSubseqMemoryCeiling_lcs_table_Probe_012"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_013",
            "string_diff_regressioncheck",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "DevProductivity_LongestCommonSubseq",
            93,
            4,
            1.6,
            89.4,
            "LongestCommonSubseqRegressionCheck_string_diff_Probe_013"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_014",
            "alignment_cost_zerodowntime",
            "O_N_LINEAR_LONGESTCOMMONSUBSEQ",
            "RealTimeAds_LongestCommonSubseq",
            125,
            5,
            1.75,
            94.5,
            "LongestCommonSubseqZeroDowntime_alignment_cost_Probe_014"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_015",
            "palindromic_subseq_staffreview",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "DistributedKV_LongestCommonSubseq",
            163,
            1,
            1.9,
            89.8,
            "LongestCommonSubseqStaffReview_palindromic_subseq_Probe_015"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_016",
            "edit_distance_edgeboundary",
            "O_N_SQRT_N_LONGESTCOMMONSUBSEQ",
            "CloudInfra_LongestCommonSubseq",
            205,
            2,
            2.05,
            83.9,
            "LongestCommonSubseqEdgeBoundary_edit_distance_Probe_016"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_017",
            "lcs_table_faultrecovery",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "HyperScaleDB_LongestCommonSubseq",
            190,
            3,
            2.2,
            75.2,
            "LongestCommonSubseqFaultRecovery_lcs_table_Probe_017"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_018",
            "string_diff_shardrebalance",
            "O_1_CONST_LONGESTCOMMONSUBSEQ",
            "DevProductivity_LongestCommonSubseq",
            20,
            4,
            1.0,
            93.8,
            "LongestCommonSubseqShardRebalance_string_diff_Probe_018"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_019",
            "alignment_cost_lockcontention",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "RealTimeAds_LongestCommonSubseq",
            38,
            5,
            1.15,
            90.8,
            "LongestCommonSubseqLockContention_alignment_cost_Probe_019"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_020",
            "palindromic_subseq_invariantaudit",
            "O_N_LINEAR_LONGESTCOMMONSUBSEQ",
            "DistributedKV_LongestCommonSubseq",
            70,
            1,
            1.3,
            86.1,
            "LongestCommonSubseqInvariantAudit_palindromic_subseq_Probe_020"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_021",
            "edit_distance_failoverdrill",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "CloudInfra_LongestCommonSubseq",
            108,
            2,
            1.45,
            91.2,
            "LongestCommonSubseqFailoverDrill_edit_distance_Probe_021"
        ));
        return batch;
    }

    private static List<LongestCommonSubseqScenarioSpec> loadPhaseTwoEntries() {
        List<LongestCommonSubseqScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_022",
            "lcs_table_lockcontention",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "FinTechLedger_LongestCommonSubseq",
            215,
            3,
            1.6,
            78.0,
            "LongestCommonSubseqLockContention_lcs_table_Probe_022"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_023",
            "string_diff_invariantaudit",
            "O_1_CONST_LONGESTCOMMONSUBSEQ",
            "EdgeSecurity_LongestCommonSubseq",
            45,
            4,
            1.75,
            96.0,
            "LongestCommonSubseqInvariantAudit_string_diff_Probe_023"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_024",
            "alignment_cost_failoverdrill",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "CorePlatform_LongestCommonSubseq",
            63,
            5,
            1.9,
            93.6,
            "LongestCommonSubseqFailoverDrill_alignment_cost_Probe_024"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_025",
            "palindromic_subseq_productiontrace",
            "O_N_LINEAR_LONGESTCOMMONSUBSEQ",
            "AutonomousML_LongestCommonSubseq",
            95,
            1,
            2.05,
            88.9,
            "LongestCommonSubseqProductionTrace_palindromic_subseq_Probe_025"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_026",
            "edit_distance_baseline",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "StreamIngest_LongestCommonSubseq",
            133,
            2,
            2.2,
            84.2,
            "LongestCommonSubseqBaseline_edit_distance_Probe_026"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_027",
            "lcs_table_streamingload",
            "O_N_SQRT_N_LONGESTCOMMONSUBSEQ",
            "FinTechLedger_LongestCommonSubseq",
            175,
            3,
            1.0,
            78.3,
            "LongestCommonSubseqStreamingLoad_lcs_table_Probe_027"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_028",
            "string_diff_scaleout",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "EdgeSecurity_LongestCommonSubseq",
            245,
            4,
            1.15,
            79.4,
            "LongestCommonSubseqScaleOut_string_diff_Probe_028"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_029",
            "alignment_cost_latencybudget",
            "O_1_CONST_LONGESTCOMMONSUBSEQ",
            "CorePlatform_LongestCommonSubseq",
            75,
            5,
            1.3,
            96.0,
            "LongestCommonSubseqLatencyBudget_alignment_cost_Probe_029"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_030",
            "palindromic_subseq_memoryceiling",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "AutonomousML_LongestCommonSubseq",
            93,
            1,
            1.45,
            95.0,
            "LongestCommonSubseqMemoryCeiling_palindromic_subseq_Probe_030"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_031",
            "edit_distance_regressioncheck",
            "O_N_LINEAR_LONGESTCOMMONSUBSEQ",
            "StreamIngest_LongestCommonSubseq",
            125,
            2,
            1.6,
            90.3,
            "LongestCommonSubseqRegressionCheck_edit_distance_Probe_031"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_032",
            "lcs_table_zerodowntime",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "FinTechLedger_LongestCommonSubseq",
            163,
            3,
            1.75,
            85.6,
            "LongestCommonSubseqZeroDowntime_lcs_table_Probe_032"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_033",
            "string_diff_staffreview",
            "O_N_SQRT_N_LONGESTCOMMONSUBSEQ",
            "EdgeSecurity_LongestCommonSubseq",
            205,
            4,
            1.9,
            79.7,
            "LongestCommonSubseqStaffReview_string_diff_Probe_033"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_034",
            "alignment_cost_edgeboundary",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "CorePlatform_LongestCommonSubseq",
            190,
            5,
            2.05,
            71.0,
            "LongestCommonSubseqEdgeBoundary_alignment_cost_Probe_034"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_035",
            "palindromic_subseq_faultrecovery",
            "O_1_CONST_LONGESTCOMMONSUBSEQ",
            "AutonomousML_LongestCommonSubseq",
            20,
            1,
            2.2,
            96.0,
            "LongestCommonSubseqFaultRecovery_palindromic_subseq_Probe_035"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_036",
            "edit_distance_shardrebalance",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "StreamIngest_LongestCommonSubseq",
            38,
            2,
            1.0,
            96.0,
            "LongestCommonSubseqShardRebalance_edit_distance_Probe_036"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_037",
            "lcs_table_lockcontention",
            "O_N_LINEAR_LONGESTCOMMONSUBSEQ",
            "FinTechLedger_LongestCommonSubseq",
            70,
            3,
            1.15,
            91.7,
            "LongestCommonSubseqLockContention_lcs_table_Probe_037"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_038",
            "string_diff_invariantaudit",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "EdgeSecurity_LongestCommonSubseq",
            108,
            4,
            1.3,
            87.0,
            "LongestCommonSubseqInvariantAudit_string_diff_Probe_038"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_039",
            "alignment_cost_failoverdrill",
            "O_N_SQRT_N_LONGESTCOMMONSUBSEQ",
            "CorePlatform_LongestCommonSubseq",
            150,
            5,
            1.45,
            81.1,
            "LongestCommonSubseqFailoverDrill_alignment_cost_Probe_039"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_040",
            "palindromic_subseq_productiontrace",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "AutonomousML_LongestCommonSubseq",
            220,
            1,
            1.6,
            72.4,
            "LongestCommonSubseqProductionTrace_palindromic_subseq_Probe_040"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_041",
            "edit_distance_baseline",
            "O_1_CONST_LONGESTCOMMONSUBSEQ",
            "StreamIngest_LongestCommonSubseq",
            50,
            2,
            1.75,
            91.0,
            "LongestCommonSubseqBaseline_edit_distance_Probe_041"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_042",
            "lcs_table_streamingload",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "FinTechLedger_LongestCommonSubseq",
            68,
            3,
            1.9,
            96.0,
            "LongestCommonSubseqStreamingLoad_lcs_table_Probe_042"
        ));
        return batch;
    }

    private static List<LongestCommonSubseqScenarioSpec> loadPhaseThreeEntries() {
        List<LongestCommonSubseqScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_043",
            "string_diff_productiontrace",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "RealTimeAds_LongestCommonSubseq",
            133,
            4,
            2.05,
            89.8,
            "LongestCommonSubseqProductionTrace_string_diff_Probe_043"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_044",
            "alignment_cost_baseline",
            "O_N_SQRT_N_LONGESTCOMMONSUBSEQ",
            "DistributedKV_LongestCommonSubseq",
            175,
            5,
            2.2,
            83.9,
            "LongestCommonSubseqBaseline_alignment_cost_Probe_044"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_045",
            "palindromic_subseq_streamingload",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "CloudInfra_LongestCommonSubseq",
            245,
            1,
            1.0,
            75.2,
            "LongestCommonSubseqStreamingLoad_palindromic_subseq_Probe_045"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_046",
            "edit_distance_scaleout",
            "O_1_CONST_LONGESTCOMMONSUBSEQ",
            "HyperScaleDB_LongestCommonSubseq",
            75,
            2,
            1.15,
            93.8,
            "LongestCommonSubseqScaleOut_edit_distance_Probe_046"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_047",
            "lcs_table_latencybudget",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "DevProductivity_LongestCommonSubseq",
            93,
            3,
            1.3,
            90.8,
            "LongestCommonSubseqLatencyBudget_lcs_table_Probe_047"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_048",
            "string_diff_memoryceiling",
            "O_N_LINEAR_LONGESTCOMMONSUBSEQ",
            "RealTimeAds_LongestCommonSubseq",
            125,
            4,
            1.45,
            86.1,
            "LongestCommonSubseqMemoryCeiling_string_diff_Probe_048"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_049",
            "alignment_cost_regressioncheck",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "DistributedKV_LongestCommonSubseq",
            163,
            5,
            1.6,
            91.2,
            "LongestCommonSubseqRegressionCheck_alignment_cost_Probe_049"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_050",
            "palindromic_subseq_zerodowntime",
            "O_N_SQRT_N_LONGESTCOMMONSUBSEQ",
            "CloudInfra_LongestCommonSubseq",
            205,
            1,
            1.75,
            85.3,
            "LongestCommonSubseqZeroDowntime_palindromic_subseq_Probe_050"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_051",
            "edit_distance_staffreview",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "HyperScaleDB_LongestCommonSubseq",
            190,
            2,
            1.9,
            76.6,
            "LongestCommonSubseqStaffReview_edit_distance_Probe_051"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_052",
            "lcs_table_edgeboundary",
            "O_1_CONST_LONGESTCOMMONSUBSEQ",
            "DevProductivity_LongestCommonSubseq",
            20,
            3,
            2.05,
            95.2,
            "LongestCommonSubseqEdgeBoundary_lcs_table_Probe_052"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_053",
            "string_diff_faultrecovery",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "RealTimeAds_LongestCommonSubseq",
            38,
            4,
            2.2,
            92.2,
            "LongestCommonSubseqFaultRecovery_string_diff_Probe_053"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_054",
            "alignment_cost_shardrebalance",
            "O_N_LINEAR_LONGESTCOMMONSUBSEQ",
            "DistributedKV_LongestCommonSubseq",
            70,
            5,
            1.0,
            87.5,
            "LongestCommonSubseqShardRebalance_alignment_cost_Probe_054"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_055",
            "palindromic_subseq_lockcontention",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "CloudInfra_LongestCommonSubseq",
            108,
            1,
            1.15,
            82.8,
            "LongestCommonSubseqLockContention_palindromic_subseq_Probe_055"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_056",
            "edit_distance_invariantaudit",
            "O_N_SQRT_N_LONGESTCOMMONSUBSEQ",
            "HyperScaleDB_LongestCommonSubseq",
            150,
            2,
            1.3,
            86.7,
            "LongestCommonSubseqInvariantAudit_edit_distance_Probe_056"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_057",
            "lcs_table_failoverdrill",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "DevProductivity_LongestCommonSubseq",
            220,
            3,
            1.45,
            78.0,
            "LongestCommonSubseqFailoverDrill_lcs_table_Probe_057"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_058",
            "string_diff_productiontrace",
            "O_1_CONST_LONGESTCOMMONSUBSEQ",
            "RealTimeAds_LongestCommonSubseq",
            50,
            4,
            1.6,
            96.0,
            "LongestCommonSubseqProductionTrace_string_diff_Probe_058"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_059",
            "alignment_cost_baseline",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "DistributedKV_LongestCommonSubseq",
            68,
            5,
            1.75,
            93.6,
            "LongestCommonSubseqBaseline_alignment_cost_Probe_059"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_060",
            "palindromic_subseq_streamingload",
            "O_N_LINEAR_LONGESTCOMMONSUBSEQ",
            "CloudInfra_LongestCommonSubseq",
            100,
            1,
            1.9,
            88.9,
            "LongestCommonSubseqStreamingLoad_palindromic_subseq_Probe_060"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_061",
            "edit_distance_scaleout",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "HyperScaleDB_LongestCommonSubseq",
            138,
            2,
            2.05,
            84.2,
            "LongestCommonSubseqScaleOut_edit_distance_Probe_061"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_062",
            "lcs_table_latencybudget",
            "O_N_SQRT_N_LONGESTCOMMONSUBSEQ",
            "DevProductivity_LongestCommonSubseq",
            180,
            3,
            2.2,
            78.3,
            "LongestCommonSubseqLatencyBudget_lcs_table_Probe_062"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_063",
            "string_diff_memoryceiling",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "RealTimeAds_LongestCommonSubseq",
            250,
            4,
            1.0,
            79.4,
            "LongestCommonSubseqMemoryCeiling_string_diff_Probe_063"
        ));
        return batch;
    }

    private static List<LongestCommonSubseqScenarioSpec> loadPhaseFourEntries() {
        List<LongestCommonSubseqScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_064",
            "alignment_cost_scaleout",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "AutonomousML_LongestCommonSubseq",
            93,
            5,
            1.15,
            96.0,
            "LongestCommonSubseqScaleOut_alignment_cost_Probe_064"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_065",
            "palindromic_subseq_latencybudget",
            "O_N_LINEAR_LONGESTCOMMONSUBSEQ",
            "StreamIngest_LongestCommonSubseq",
            125,
            1,
            1.3,
            91.7,
            "LongestCommonSubseqLatencyBudget_palindromic_subseq_Probe_065"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_066",
            "edit_distance_memoryceiling",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "FinTechLedger_LongestCommonSubseq",
            163,
            2,
            1.45,
            87.0,
            "LongestCommonSubseqMemoryCeiling_edit_distance_Probe_066"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_067",
            "lcs_table_regressioncheck",
            "O_N_SQRT_N_LONGESTCOMMONSUBSEQ",
            "EdgeSecurity_LongestCommonSubseq",
            205,
            3,
            1.6,
            81.1,
            "LongestCommonSubseqRegressionCheck_lcs_table_Probe_067"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_068",
            "string_diff_zerodowntime",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "CorePlatform_LongestCommonSubseq",
            190,
            4,
            1.75,
            72.4,
            "LongestCommonSubseqZeroDowntime_string_diff_Probe_068"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_069",
            "alignment_cost_staffreview",
            "O_1_CONST_LONGESTCOMMONSUBSEQ",
            "AutonomousML_LongestCommonSubseq",
            20,
            5,
            1.9,
            91.0,
            "LongestCommonSubseqStaffReview_alignment_cost_Probe_069"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_070",
            "palindromic_subseq_edgeboundary",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "StreamIngest_LongestCommonSubseq",
            38,
            1,
            2.05,
            96.0,
            "LongestCommonSubseqEdgeBoundary_palindromic_subseq_Probe_070"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_071",
            "edit_distance_faultrecovery",
            "O_N_LINEAR_LONGESTCOMMONSUBSEQ",
            "FinTechLedger_LongestCommonSubseq",
            70,
            2,
            2.2,
            93.1,
            "LongestCommonSubseqFaultRecovery_edit_distance_Probe_071"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_072",
            "lcs_table_shardrebalance",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "EdgeSecurity_LongestCommonSubseq",
            108,
            3,
            1.0,
            88.4,
            "LongestCommonSubseqShardRebalance_lcs_table_Probe_072"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_073",
            "string_diff_lockcontention",
            "O_N_SQRT_N_LONGESTCOMMONSUBSEQ",
            "CorePlatform_LongestCommonSubseq",
            150,
            4,
            1.15,
            82.5,
            "LongestCommonSubseqLockContention_string_diff_Probe_073"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_074",
            "alignment_cost_invariantaudit",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "AutonomousML_LongestCommonSubseq",
            220,
            5,
            1.3,
            73.8,
            "LongestCommonSubseqInvariantAudit_alignment_cost_Probe_074"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_075",
            "palindromic_subseq_failoverdrill",
            "O_1_CONST_LONGESTCOMMONSUBSEQ",
            "StreamIngest_LongestCommonSubseq",
            50,
            1,
            1.45,
            92.4,
            "LongestCommonSubseqFailoverDrill_palindromic_subseq_Probe_075"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_076",
            "edit_distance_productiontrace",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "FinTechLedger_LongestCommonSubseq",
            68,
            2,
            1.6,
            89.4,
            "LongestCommonSubseqProductionTrace_edit_distance_Probe_076"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_077",
            "lcs_table_baseline",
            "O_N_LINEAR_LONGESTCOMMONSUBSEQ",
            "EdgeSecurity_LongestCommonSubseq",
            100,
            3,
            1.75,
            94.5,
            "LongestCommonSubseqBaseline_lcs_table_Probe_077"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_078",
            "string_diff_streamingload",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "CorePlatform_LongestCommonSubseq",
            138,
            4,
            1.9,
            89.8,
            "LongestCommonSubseqStreamingLoad_string_diff_Probe_078"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_079",
            "alignment_cost_scaleout",
            "O_N_SQRT_N_LONGESTCOMMONSUBSEQ",
            "AutonomousML_LongestCommonSubseq",
            180,
            5,
            2.05,
            83.9,
            "LongestCommonSubseqScaleOut_alignment_cost_Probe_079"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_080",
            "palindromic_subseq_latencybudget",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "StreamIngest_LongestCommonSubseq",
            250,
            1,
            2.2,
            75.2,
            "LongestCommonSubseqLatencyBudget_palindromic_subseq_Probe_080"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_081",
            "edit_distance_memoryceiling",
            "O_1_CONST_LONGESTCOMMONSUBSEQ",
            "FinTechLedger_LongestCommonSubseq",
            80,
            2,
            1.0,
            93.8,
            "LongestCommonSubseqMemoryCeiling_edit_distance_Probe_081"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_082",
            "lcs_table_regressioncheck",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "EdgeSecurity_LongestCommonSubseq",
            98,
            3,
            1.15,
            90.8,
            "LongestCommonSubseqRegressionCheck_lcs_table_Probe_082"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_083",
            "string_diff_zerodowntime",
            "O_N_LINEAR_LONGESTCOMMONSUBSEQ",
            "CorePlatform_LongestCommonSubseq",
            130,
            4,
            1.3,
            86.1,
            "LongestCommonSubseqZeroDowntime_string_diff_Probe_083"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_084",
            "alignment_cost_staffreview",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "AutonomousML_LongestCommonSubseq",
            168,
            5,
            1.45,
            91.2,
            "LongestCommonSubseqStaffReview_alignment_cost_Probe_084"
        ));
        return batch;
    }

    private static List<LongestCommonSubseqScenarioSpec> loadPhaseFiveEntries() {
        List<LongestCommonSubseqScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_085",
            "palindromic_subseq_regressioncheck",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "HyperScaleDB_LongestCommonSubseq",
            190,
            1,
            1.6,
            78.0,
            "LongestCommonSubseqRegressionCheck_palindromic_subseq_Probe_085"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_086",
            "edit_distance_zerodowntime",
            "O_1_CONST_LONGESTCOMMONSUBSEQ",
            "DevProductivity_LongestCommonSubseq",
            20,
            2,
            1.75,
            96.0,
            "LongestCommonSubseqZeroDowntime_edit_distance_Probe_086"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_087",
            "lcs_table_staffreview",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "RealTimeAds_LongestCommonSubseq",
            38,
            3,
            1.9,
            93.6,
            "LongestCommonSubseqStaffReview_lcs_table_Probe_087"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_088",
            "string_diff_edgeboundary",
            "O_N_LINEAR_LONGESTCOMMONSUBSEQ",
            "DistributedKV_LongestCommonSubseq",
            70,
            4,
            2.05,
            88.9,
            "LongestCommonSubseqEdgeBoundary_string_diff_Probe_088"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_089",
            "alignment_cost_faultrecovery",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "CloudInfra_LongestCommonSubseq",
            108,
            5,
            2.2,
            84.2,
            "LongestCommonSubseqFaultRecovery_alignment_cost_Probe_089"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_090",
            "palindromic_subseq_shardrebalance",
            "O_N_SQRT_N_LONGESTCOMMONSUBSEQ",
            "HyperScaleDB_LongestCommonSubseq",
            150,
            1,
            1.0,
            78.3,
            "LongestCommonSubseqShardRebalance_palindromic_subseq_Probe_090"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_091",
            "edit_distance_lockcontention",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "DevProductivity_LongestCommonSubseq",
            220,
            2,
            1.15,
            79.4,
            "LongestCommonSubseqLockContention_edit_distance_Probe_091"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_092",
            "lcs_table_invariantaudit",
            "O_1_CONST_LONGESTCOMMONSUBSEQ",
            "RealTimeAds_LongestCommonSubseq",
            50,
            3,
            1.3,
            96.0,
            "LongestCommonSubseqInvariantAudit_lcs_table_Probe_092"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_093",
            "string_diff_failoverdrill",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "DistributedKV_LongestCommonSubseq",
            68,
            4,
            1.45,
            95.0,
            "LongestCommonSubseqFailoverDrill_string_diff_Probe_093"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_094",
            "alignment_cost_productiontrace",
            "O_N_LINEAR_LONGESTCOMMONSUBSEQ",
            "CloudInfra_LongestCommonSubseq",
            100,
            5,
            1.6,
            90.3,
            "LongestCommonSubseqProductionTrace_alignment_cost_Probe_094"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_095",
            "palindromic_subseq_baseline",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "HyperScaleDB_LongestCommonSubseq",
            138,
            1,
            1.75,
            85.6,
            "LongestCommonSubseqBaseline_palindromic_subseq_Probe_095"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_096",
            "edit_distance_streamingload",
            "O_N_SQRT_N_LONGESTCOMMONSUBSEQ",
            "DevProductivity_LongestCommonSubseq",
            180,
            2,
            1.9,
            79.7,
            "LongestCommonSubseqStreamingLoad_edit_distance_Probe_096"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_097",
            "lcs_table_scaleout",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "RealTimeAds_LongestCommonSubseq",
            250,
            3,
            2.05,
            71.0,
            "LongestCommonSubseqScaleOut_lcs_table_Probe_097"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_098",
            "string_diff_latencybudget",
            "O_1_CONST_LONGESTCOMMONSUBSEQ",
            "DistributedKV_LongestCommonSubseq",
            80,
            4,
            2.2,
            96.0,
            "LongestCommonSubseqLatencyBudget_string_diff_Probe_098"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_099",
            "alignment_cost_memoryceiling",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "CloudInfra_LongestCommonSubseq",
            98,
            5,
            1.0,
            96.0,
            "LongestCommonSubseqMemoryCeiling_alignment_cost_Probe_099"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_100",
            "palindromic_subseq_regressioncheck",
            "O_N_LINEAR_LONGESTCOMMONSUBSEQ",
            "HyperScaleDB_LongestCommonSubseq",
            130,
            1,
            1.15,
            91.7,
            "LongestCommonSubseqRegressionCheck_palindromic_subseq_Probe_100"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_edit_distance_101",
            "edit_distance_zerodowntime",
            "O_N_LOG_N_LONGESTCOMMONSUBSEQ",
            "DevProductivity_LongestCommonSubseq",
            168,
            2,
            1.3,
            87.0,
            "LongestCommonSubseqZeroDowntime_edit_distance_Probe_101"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_lcs_table_102",
            "lcs_table_staffreview",
            "O_N_SQRT_N_LONGESTCOMMONSUBSEQ",
            "RealTimeAds_LongestCommonSubseq",
            125,
            3,
            1.45,
            81.1,
            "LongestCommonSubseqStaffReview_lcs_table_Probe_102"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_string_diff_103",
            "string_diff_edgeboundary",
            "O_N_2_QUAD_LONGESTCOMMONSUBSEQ",
            "DistributedKV_LongestCommonSubseq",
            195,
            4,
            1.6,
            72.4,
            "LongestCommonSubseqEdgeBoundary_string_diff_Probe_103"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_alignment_cost_104",
            "alignment_cost_faultrecovery",
            "O_1_CONST_LONGESTCOMMONSUBSEQ",
            "CloudInfra_LongestCommonSubseq",
            25,
            5,
            1.75,
            91.0,
            "LongestCommonSubseqFaultRecovery_alignment_cost_Probe_104"
        ));
        batch.add(new LongestCommonSubseqScenarioSpec(
            "longest_common_subseq_palindromic_subseq_105",
            "palindromic_subseq_shardrebalance",
            "O_LOG_N_LONGESTCOMMONSUBSEQ",
            "HyperScaleDB_LongestCommonSubseq",
            43,
            1,
            1.9,
            96.0,
            "LongestCommonSubseqShardRebalance_palindromic_subseq_Probe_105"
        ));
        return batch;
    }

    public double computeLongestCommonSubseqEditDistanceMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for LongestCommonSubseq.edit_distance");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeLongestCommonSubseqLcsTableMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for LongestCommonSubseq.lcs_table");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeLongestCommonSubseqStringDiffMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for LongestCommonSubseq.string_diff");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeLongestCommonSubseqAlignmentCostMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for LongestCommonSubseq.alignment_cost");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeLongestCommonSubseqPalindromicSubseqMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for LongestCommonSubseq.palindromic_subseq");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
