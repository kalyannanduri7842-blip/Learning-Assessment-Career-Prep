package com.skillforge.curriculum.careeranalytics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ProctorIntegritySigCurriculumModule {

    public record ProctorIntegritySigScenarioSpec(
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

    public record ProctorIntegritySigEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<ProctorIntegritySigScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, ProctorIntegritySigScenarioSpec> registryIndex = new LinkedHashMap<>();

    public ProctorIntegritySigCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<ProctorIntegritySigScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public ProctorIntegritySigEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<ProctorIntegritySigScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new ProctorIntegritySigEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<ProctorIntegritySigScenarioSpec> loadPhaseOneEntries() {
        List<ProctorIntegritySigScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_001",
            "paste_burst_ratio_edgeboundary",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "CloudInfra_ProctorIntegritySig",
            33,
            2,
            1.15,
            96.0,
            "ProctorIntegritySigEdgeBoundary_paste_burst_ratio_Probe_001"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_002",
            "focus_blur_count_faultrecovery",
            "O_N_LINEAR_PROCTORINTEGRITYSIG",
            "HyperScaleDB_ProctorIntegritySig",
            65,
            3,
            1.3,
            91.7,
            "ProctorIntegritySigFaultRecovery_focus_blur_count_Probe_002"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_003",
            "keystroke_entropy_shardrebalance",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "DevProductivity_ProctorIntegritySig",
            103,
            4,
            1.45,
            87.0,
            "ProctorIntegritySigShardRebalance_keystroke_entropy_Probe_003"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_004",
            "similarity_moss_ast_lockcontention",
            "O_N_SQRT_N_PROCTORINTEGRITYSIG",
            "RealTimeAds_ProctorIntegritySig",
            145,
            5,
            1.6,
            81.1,
            "ProctorIntegritySigLockContention_similarity_moss_ast_Probe_004"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_005",
            "false_pos_guard_invariantaudit",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "DistributedKV_ProctorIntegritySig",
            215,
            1,
            1.75,
            72.4,
            "ProctorIntegritySigInvariantAudit_false_pos_guard_Probe_005"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_006",
            "paste_burst_ratio_failoverdrill",
            "O_1_CONST_PROCTORINTEGRITYSIG",
            "CloudInfra_ProctorIntegritySig",
            45,
            2,
            1.9,
            91.0,
            "ProctorIntegritySigFailoverDrill_paste_burst_ratio_Probe_006"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_007",
            "focus_blur_count_productiontrace",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "HyperScaleDB_ProctorIntegritySig",
            63,
            3,
            2.05,
            96.0,
            "ProctorIntegritySigProductionTrace_focus_blur_count_Probe_007"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_008",
            "keystroke_entropy_baseline",
            "O_N_LINEAR_PROCTORINTEGRITYSIG",
            "DevProductivity_ProctorIntegritySig",
            95,
            4,
            2.2,
            93.1,
            "ProctorIntegritySigBaseline_keystroke_entropy_Probe_008"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_009",
            "similarity_moss_ast_streamingload",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "RealTimeAds_ProctorIntegritySig",
            133,
            5,
            1.0,
            88.4,
            "ProctorIntegritySigStreamingLoad_similarity_moss_ast_Probe_009"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_010",
            "false_pos_guard_scaleout",
            "O_N_SQRT_N_PROCTORINTEGRITYSIG",
            "DistributedKV_ProctorIntegritySig",
            175,
            1,
            1.15,
            82.5,
            "ProctorIntegritySigScaleOut_false_pos_guard_Probe_010"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_011",
            "paste_burst_ratio_latencybudget",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "CloudInfra_ProctorIntegritySig",
            245,
            2,
            1.3,
            73.8,
            "ProctorIntegritySigLatencyBudget_paste_burst_ratio_Probe_011"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_012",
            "focus_blur_count_memoryceiling",
            "O_1_CONST_PROCTORINTEGRITYSIG",
            "HyperScaleDB_ProctorIntegritySig",
            75,
            3,
            1.45,
            92.4,
            "ProctorIntegritySigMemoryCeiling_focus_blur_count_Probe_012"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_013",
            "keystroke_entropy_regressioncheck",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "DevProductivity_ProctorIntegritySig",
            93,
            4,
            1.6,
            89.4,
            "ProctorIntegritySigRegressionCheck_keystroke_entropy_Probe_013"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_014",
            "similarity_moss_ast_zerodowntime",
            "O_N_LINEAR_PROCTORINTEGRITYSIG",
            "RealTimeAds_ProctorIntegritySig",
            125,
            5,
            1.75,
            94.5,
            "ProctorIntegritySigZeroDowntime_similarity_moss_ast_Probe_014"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_015",
            "false_pos_guard_staffreview",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "DistributedKV_ProctorIntegritySig",
            163,
            1,
            1.9,
            89.8,
            "ProctorIntegritySigStaffReview_false_pos_guard_Probe_015"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_016",
            "paste_burst_ratio_edgeboundary",
            "O_N_SQRT_N_PROCTORINTEGRITYSIG",
            "CloudInfra_ProctorIntegritySig",
            205,
            2,
            2.05,
            83.9,
            "ProctorIntegritySigEdgeBoundary_paste_burst_ratio_Probe_016"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_017",
            "focus_blur_count_faultrecovery",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "HyperScaleDB_ProctorIntegritySig",
            190,
            3,
            2.2,
            75.2,
            "ProctorIntegritySigFaultRecovery_focus_blur_count_Probe_017"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_018",
            "keystroke_entropy_shardrebalance",
            "O_1_CONST_PROCTORINTEGRITYSIG",
            "DevProductivity_ProctorIntegritySig",
            20,
            4,
            1.0,
            93.8,
            "ProctorIntegritySigShardRebalance_keystroke_entropy_Probe_018"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_019",
            "similarity_moss_ast_lockcontention",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "RealTimeAds_ProctorIntegritySig",
            38,
            5,
            1.15,
            90.8,
            "ProctorIntegritySigLockContention_similarity_moss_ast_Probe_019"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_020",
            "false_pos_guard_invariantaudit",
            "O_N_LINEAR_PROCTORINTEGRITYSIG",
            "DistributedKV_ProctorIntegritySig",
            70,
            1,
            1.3,
            86.1,
            "ProctorIntegritySigInvariantAudit_false_pos_guard_Probe_020"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_021",
            "paste_burst_ratio_failoverdrill",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "CloudInfra_ProctorIntegritySig",
            108,
            2,
            1.45,
            91.2,
            "ProctorIntegritySigFailoverDrill_paste_burst_ratio_Probe_021"
        ));
        return batch;
    }

    private static List<ProctorIntegritySigScenarioSpec> loadPhaseTwoEntries() {
        List<ProctorIntegritySigScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_022",
            "focus_blur_count_lockcontention",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "FinTechLedger_ProctorIntegritySig",
            215,
            3,
            1.6,
            78.0,
            "ProctorIntegritySigLockContention_focus_blur_count_Probe_022"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_023",
            "keystroke_entropy_invariantaudit",
            "O_1_CONST_PROCTORINTEGRITYSIG",
            "EdgeSecurity_ProctorIntegritySig",
            45,
            4,
            1.75,
            96.0,
            "ProctorIntegritySigInvariantAudit_keystroke_entropy_Probe_023"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_024",
            "similarity_moss_ast_failoverdrill",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "CorePlatform_ProctorIntegritySig",
            63,
            5,
            1.9,
            93.6,
            "ProctorIntegritySigFailoverDrill_similarity_moss_ast_Probe_024"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_025",
            "false_pos_guard_productiontrace",
            "O_N_LINEAR_PROCTORINTEGRITYSIG",
            "AutonomousML_ProctorIntegritySig",
            95,
            1,
            2.05,
            88.9,
            "ProctorIntegritySigProductionTrace_false_pos_guard_Probe_025"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_026",
            "paste_burst_ratio_baseline",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "StreamIngest_ProctorIntegritySig",
            133,
            2,
            2.2,
            84.2,
            "ProctorIntegritySigBaseline_paste_burst_ratio_Probe_026"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_027",
            "focus_blur_count_streamingload",
            "O_N_SQRT_N_PROCTORINTEGRITYSIG",
            "FinTechLedger_ProctorIntegritySig",
            175,
            3,
            1.0,
            78.3,
            "ProctorIntegritySigStreamingLoad_focus_blur_count_Probe_027"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_028",
            "keystroke_entropy_scaleout",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "EdgeSecurity_ProctorIntegritySig",
            245,
            4,
            1.15,
            79.4,
            "ProctorIntegritySigScaleOut_keystroke_entropy_Probe_028"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_029",
            "similarity_moss_ast_latencybudget",
            "O_1_CONST_PROCTORINTEGRITYSIG",
            "CorePlatform_ProctorIntegritySig",
            75,
            5,
            1.3,
            96.0,
            "ProctorIntegritySigLatencyBudget_similarity_moss_ast_Probe_029"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_030",
            "false_pos_guard_memoryceiling",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "AutonomousML_ProctorIntegritySig",
            93,
            1,
            1.45,
            95.0,
            "ProctorIntegritySigMemoryCeiling_false_pos_guard_Probe_030"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_031",
            "paste_burst_ratio_regressioncheck",
            "O_N_LINEAR_PROCTORINTEGRITYSIG",
            "StreamIngest_ProctorIntegritySig",
            125,
            2,
            1.6,
            90.3,
            "ProctorIntegritySigRegressionCheck_paste_burst_ratio_Probe_031"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_032",
            "focus_blur_count_zerodowntime",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "FinTechLedger_ProctorIntegritySig",
            163,
            3,
            1.75,
            85.6,
            "ProctorIntegritySigZeroDowntime_focus_blur_count_Probe_032"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_033",
            "keystroke_entropy_staffreview",
            "O_N_SQRT_N_PROCTORINTEGRITYSIG",
            "EdgeSecurity_ProctorIntegritySig",
            205,
            4,
            1.9,
            79.7,
            "ProctorIntegritySigStaffReview_keystroke_entropy_Probe_033"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_034",
            "similarity_moss_ast_edgeboundary",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "CorePlatform_ProctorIntegritySig",
            190,
            5,
            2.05,
            71.0,
            "ProctorIntegritySigEdgeBoundary_similarity_moss_ast_Probe_034"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_035",
            "false_pos_guard_faultrecovery",
            "O_1_CONST_PROCTORINTEGRITYSIG",
            "AutonomousML_ProctorIntegritySig",
            20,
            1,
            2.2,
            96.0,
            "ProctorIntegritySigFaultRecovery_false_pos_guard_Probe_035"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_036",
            "paste_burst_ratio_shardrebalance",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "StreamIngest_ProctorIntegritySig",
            38,
            2,
            1.0,
            96.0,
            "ProctorIntegritySigShardRebalance_paste_burst_ratio_Probe_036"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_037",
            "focus_blur_count_lockcontention",
            "O_N_LINEAR_PROCTORINTEGRITYSIG",
            "FinTechLedger_ProctorIntegritySig",
            70,
            3,
            1.15,
            91.7,
            "ProctorIntegritySigLockContention_focus_blur_count_Probe_037"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_038",
            "keystroke_entropy_invariantaudit",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "EdgeSecurity_ProctorIntegritySig",
            108,
            4,
            1.3,
            87.0,
            "ProctorIntegritySigInvariantAudit_keystroke_entropy_Probe_038"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_039",
            "similarity_moss_ast_failoverdrill",
            "O_N_SQRT_N_PROCTORINTEGRITYSIG",
            "CorePlatform_ProctorIntegritySig",
            150,
            5,
            1.45,
            81.1,
            "ProctorIntegritySigFailoverDrill_similarity_moss_ast_Probe_039"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_040",
            "false_pos_guard_productiontrace",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "AutonomousML_ProctorIntegritySig",
            220,
            1,
            1.6,
            72.4,
            "ProctorIntegritySigProductionTrace_false_pos_guard_Probe_040"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_041",
            "paste_burst_ratio_baseline",
            "O_1_CONST_PROCTORINTEGRITYSIG",
            "StreamIngest_ProctorIntegritySig",
            50,
            2,
            1.75,
            91.0,
            "ProctorIntegritySigBaseline_paste_burst_ratio_Probe_041"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_042",
            "focus_blur_count_streamingload",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "FinTechLedger_ProctorIntegritySig",
            68,
            3,
            1.9,
            96.0,
            "ProctorIntegritySigStreamingLoad_focus_blur_count_Probe_042"
        ));
        return batch;
    }

    private static List<ProctorIntegritySigScenarioSpec> loadPhaseThreeEntries() {
        List<ProctorIntegritySigScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_043",
            "keystroke_entropy_productiontrace",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "RealTimeAds_ProctorIntegritySig",
            133,
            4,
            2.05,
            89.8,
            "ProctorIntegritySigProductionTrace_keystroke_entropy_Probe_043"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_044",
            "similarity_moss_ast_baseline",
            "O_N_SQRT_N_PROCTORINTEGRITYSIG",
            "DistributedKV_ProctorIntegritySig",
            175,
            5,
            2.2,
            83.9,
            "ProctorIntegritySigBaseline_similarity_moss_ast_Probe_044"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_045",
            "false_pos_guard_streamingload",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "CloudInfra_ProctorIntegritySig",
            245,
            1,
            1.0,
            75.2,
            "ProctorIntegritySigStreamingLoad_false_pos_guard_Probe_045"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_046",
            "paste_burst_ratio_scaleout",
            "O_1_CONST_PROCTORINTEGRITYSIG",
            "HyperScaleDB_ProctorIntegritySig",
            75,
            2,
            1.15,
            93.8,
            "ProctorIntegritySigScaleOut_paste_burst_ratio_Probe_046"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_047",
            "focus_blur_count_latencybudget",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "DevProductivity_ProctorIntegritySig",
            93,
            3,
            1.3,
            90.8,
            "ProctorIntegritySigLatencyBudget_focus_blur_count_Probe_047"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_048",
            "keystroke_entropy_memoryceiling",
            "O_N_LINEAR_PROCTORINTEGRITYSIG",
            "RealTimeAds_ProctorIntegritySig",
            125,
            4,
            1.45,
            86.1,
            "ProctorIntegritySigMemoryCeiling_keystroke_entropy_Probe_048"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_049",
            "similarity_moss_ast_regressioncheck",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "DistributedKV_ProctorIntegritySig",
            163,
            5,
            1.6,
            91.2,
            "ProctorIntegritySigRegressionCheck_similarity_moss_ast_Probe_049"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_050",
            "false_pos_guard_zerodowntime",
            "O_N_SQRT_N_PROCTORINTEGRITYSIG",
            "CloudInfra_ProctorIntegritySig",
            205,
            1,
            1.75,
            85.3,
            "ProctorIntegritySigZeroDowntime_false_pos_guard_Probe_050"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_051",
            "paste_burst_ratio_staffreview",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "HyperScaleDB_ProctorIntegritySig",
            190,
            2,
            1.9,
            76.6,
            "ProctorIntegritySigStaffReview_paste_burst_ratio_Probe_051"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_052",
            "focus_blur_count_edgeboundary",
            "O_1_CONST_PROCTORINTEGRITYSIG",
            "DevProductivity_ProctorIntegritySig",
            20,
            3,
            2.05,
            95.2,
            "ProctorIntegritySigEdgeBoundary_focus_blur_count_Probe_052"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_053",
            "keystroke_entropy_faultrecovery",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "RealTimeAds_ProctorIntegritySig",
            38,
            4,
            2.2,
            92.2,
            "ProctorIntegritySigFaultRecovery_keystroke_entropy_Probe_053"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_054",
            "similarity_moss_ast_shardrebalance",
            "O_N_LINEAR_PROCTORINTEGRITYSIG",
            "DistributedKV_ProctorIntegritySig",
            70,
            5,
            1.0,
            87.5,
            "ProctorIntegritySigShardRebalance_similarity_moss_ast_Probe_054"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_055",
            "false_pos_guard_lockcontention",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "CloudInfra_ProctorIntegritySig",
            108,
            1,
            1.15,
            82.8,
            "ProctorIntegritySigLockContention_false_pos_guard_Probe_055"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_056",
            "paste_burst_ratio_invariantaudit",
            "O_N_SQRT_N_PROCTORINTEGRITYSIG",
            "HyperScaleDB_ProctorIntegritySig",
            150,
            2,
            1.3,
            86.7,
            "ProctorIntegritySigInvariantAudit_paste_burst_ratio_Probe_056"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_057",
            "focus_blur_count_failoverdrill",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "DevProductivity_ProctorIntegritySig",
            220,
            3,
            1.45,
            78.0,
            "ProctorIntegritySigFailoverDrill_focus_blur_count_Probe_057"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_058",
            "keystroke_entropy_productiontrace",
            "O_1_CONST_PROCTORINTEGRITYSIG",
            "RealTimeAds_ProctorIntegritySig",
            50,
            4,
            1.6,
            96.0,
            "ProctorIntegritySigProductionTrace_keystroke_entropy_Probe_058"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_059",
            "similarity_moss_ast_baseline",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "DistributedKV_ProctorIntegritySig",
            68,
            5,
            1.75,
            93.6,
            "ProctorIntegritySigBaseline_similarity_moss_ast_Probe_059"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_060",
            "false_pos_guard_streamingload",
            "O_N_LINEAR_PROCTORINTEGRITYSIG",
            "CloudInfra_ProctorIntegritySig",
            100,
            1,
            1.9,
            88.9,
            "ProctorIntegritySigStreamingLoad_false_pos_guard_Probe_060"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_061",
            "paste_burst_ratio_scaleout",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "HyperScaleDB_ProctorIntegritySig",
            138,
            2,
            2.05,
            84.2,
            "ProctorIntegritySigScaleOut_paste_burst_ratio_Probe_061"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_062",
            "focus_blur_count_latencybudget",
            "O_N_SQRT_N_PROCTORINTEGRITYSIG",
            "DevProductivity_ProctorIntegritySig",
            180,
            3,
            2.2,
            78.3,
            "ProctorIntegritySigLatencyBudget_focus_blur_count_Probe_062"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_063",
            "keystroke_entropy_memoryceiling",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "RealTimeAds_ProctorIntegritySig",
            250,
            4,
            1.0,
            79.4,
            "ProctorIntegritySigMemoryCeiling_keystroke_entropy_Probe_063"
        ));
        return batch;
    }

    private static List<ProctorIntegritySigScenarioSpec> loadPhaseFourEntries() {
        List<ProctorIntegritySigScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_064",
            "similarity_moss_ast_scaleout",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "AutonomousML_ProctorIntegritySig",
            93,
            5,
            1.15,
            96.0,
            "ProctorIntegritySigScaleOut_similarity_moss_ast_Probe_064"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_065",
            "false_pos_guard_latencybudget",
            "O_N_LINEAR_PROCTORINTEGRITYSIG",
            "StreamIngest_ProctorIntegritySig",
            125,
            1,
            1.3,
            91.7,
            "ProctorIntegritySigLatencyBudget_false_pos_guard_Probe_065"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_066",
            "paste_burst_ratio_memoryceiling",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "FinTechLedger_ProctorIntegritySig",
            163,
            2,
            1.45,
            87.0,
            "ProctorIntegritySigMemoryCeiling_paste_burst_ratio_Probe_066"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_067",
            "focus_blur_count_regressioncheck",
            "O_N_SQRT_N_PROCTORINTEGRITYSIG",
            "EdgeSecurity_ProctorIntegritySig",
            205,
            3,
            1.6,
            81.1,
            "ProctorIntegritySigRegressionCheck_focus_blur_count_Probe_067"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_068",
            "keystroke_entropy_zerodowntime",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "CorePlatform_ProctorIntegritySig",
            190,
            4,
            1.75,
            72.4,
            "ProctorIntegritySigZeroDowntime_keystroke_entropy_Probe_068"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_069",
            "similarity_moss_ast_staffreview",
            "O_1_CONST_PROCTORINTEGRITYSIG",
            "AutonomousML_ProctorIntegritySig",
            20,
            5,
            1.9,
            91.0,
            "ProctorIntegritySigStaffReview_similarity_moss_ast_Probe_069"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_070",
            "false_pos_guard_edgeboundary",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "StreamIngest_ProctorIntegritySig",
            38,
            1,
            2.05,
            96.0,
            "ProctorIntegritySigEdgeBoundary_false_pos_guard_Probe_070"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_071",
            "paste_burst_ratio_faultrecovery",
            "O_N_LINEAR_PROCTORINTEGRITYSIG",
            "FinTechLedger_ProctorIntegritySig",
            70,
            2,
            2.2,
            93.1,
            "ProctorIntegritySigFaultRecovery_paste_burst_ratio_Probe_071"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_072",
            "focus_blur_count_shardrebalance",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "EdgeSecurity_ProctorIntegritySig",
            108,
            3,
            1.0,
            88.4,
            "ProctorIntegritySigShardRebalance_focus_blur_count_Probe_072"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_073",
            "keystroke_entropy_lockcontention",
            "O_N_SQRT_N_PROCTORINTEGRITYSIG",
            "CorePlatform_ProctorIntegritySig",
            150,
            4,
            1.15,
            82.5,
            "ProctorIntegritySigLockContention_keystroke_entropy_Probe_073"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_074",
            "similarity_moss_ast_invariantaudit",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "AutonomousML_ProctorIntegritySig",
            220,
            5,
            1.3,
            73.8,
            "ProctorIntegritySigInvariantAudit_similarity_moss_ast_Probe_074"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_075",
            "false_pos_guard_failoverdrill",
            "O_1_CONST_PROCTORINTEGRITYSIG",
            "StreamIngest_ProctorIntegritySig",
            50,
            1,
            1.45,
            92.4,
            "ProctorIntegritySigFailoverDrill_false_pos_guard_Probe_075"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_076",
            "paste_burst_ratio_productiontrace",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "FinTechLedger_ProctorIntegritySig",
            68,
            2,
            1.6,
            89.4,
            "ProctorIntegritySigProductionTrace_paste_burst_ratio_Probe_076"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_077",
            "focus_blur_count_baseline",
            "O_N_LINEAR_PROCTORINTEGRITYSIG",
            "EdgeSecurity_ProctorIntegritySig",
            100,
            3,
            1.75,
            94.5,
            "ProctorIntegritySigBaseline_focus_blur_count_Probe_077"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_078",
            "keystroke_entropy_streamingload",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "CorePlatform_ProctorIntegritySig",
            138,
            4,
            1.9,
            89.8,
            "ProctorIntegritySigStreamingLoad_keystroke_entropy_Probe_078"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_079",
            "similarity_moss_ast_scaleout",
            "O_N_SQRT_N_PROCTORINTEGRITYSIG",
            "AutonomousML_ProctorIntegritySig",
            180,
            5,
            2.05,
            83.9,
            "ProctorIntegritySigScaleOut_similarity_moss_ast_Probe_079"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_080",
            "false_pos_guard_latencybudget",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "StreamIngest_ProctorIntegritySig",
            250,
            1,
            2.2,
            75.2,
            "ProctorIntegritySigLatencyBudget_false_pos_guard_Probe_080"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_081",
            "paste_burst_ratio_memoryceiling",
            "O_1_CONST_PROCTORINTEGRITYSIG",
            "FinTechLedger_ProctorIntegritySig",
            80,
            2,
            1.0,
            93.8,
            "ProctorIntegritySigMemoryCeiling_paste_burst_ratio_Probe_081"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_082",
            "focus_blur_count_regressioncheck",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "EdgeSecurity_ProctorIntegritySig",
            98,
            3,
            1.15,
            90.8,
            "ProctorIntegritySigRegressionCheck_focus_blur_count_Probe_082"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_083",
            "keystroke_entropy_zerodowntime",
            "O_N_LINEAR_PROCTORINTEGRITYSIG",
            "CorePlatform_ProctorIntegritySig",
            130,
            4,
            1.3,
            86.1,
            "ProctorIntegritySigZeroDowntime_keystroke_entropy_Probe_083"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_084",
            "similarity_moss_ast_staffreview",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "AutonomousML_ProctorIntegritySig",
            168,
            5,
            1.45,
            91.2,
            "ProctorIntegritySigStaffReview_similarity_moss_ast_Probe_084"
        ));
        return batch;
    }

    private static List<ProctorIntegritySigScenarioSpec> loadPhaseFiveEntries() {
        List<ProctorIntegritySigScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_085",
            "false_pos_guard_regressioncheck",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "HyperScaleDB_ProctorIntegritySig",
            190,
            1,
            1.6,
            78.0,
            "ProctorIntegritySigRegressionCheck_false_pos_guard_Probe_085"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_086",
            "paste_burst_ratio_zerodowntime",
            "O_1_CONST_PROCTORINTEGRITYSIG",
            "DevProductivity_ProctorIntegritySig",
            20,
            2,
            1.75,
            96.0,
            "ProctorIntegritySigZeroDowntime_paste_burst_ratio_Probe_086"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_087",
            "focus_blur_count_staffreview",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "RealTimeAds_ProctorIntegritySig",
            38,
            3,
            1.9,
            93.6,
            "ProctorIntegritySigStaffReview_focus_blur_count_Probe_087"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_088",
            "keystroke_entropy_edgeboundary",
            "O_N_LINEAR_PROCTORINTEGRITYSIG",
            "DistributedKV_ProctorIntegritySig",
            70,
            4,
            2.05,
            88.9,
            "ProctorIntegritySigEdgeBoundary_keystroke_entropy_Probe_088"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_089",
            "similarity_moss_ast_faultrecovery",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "CloudInfra_ProctorIntegritySig",
            108,
            5,
            2.2,
            84.2,
            "ProctorIntegritySigFaultRecovery_similarity_moss_ast_Probe_089"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_090",
            "false_pos_guard_shardrebalance",
            "O_N_SQRT_N_PROCTORINTEGRITYSIG",
            "HyperScaleDB_ProctorIntegritySig",
            150,
            1,
            1.0,
            78.3,
            "ProctorIntegritySigShardRebalance_false_pos_guard_Probe_090"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_091",
            "paste_burst_ratio_lockcontention",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "DevProductivity_ProctorIntegritySig",
            220,
            2,
            1.15,
            79.4,
            "ProctorIntegritySigLockContention_paste_burst_ratio_Probe_091"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_092",
            "focus_blur_count_invariantaudit",
            "O_1_CONST_PROCTORINTEGRITYSIG",
            "RealTimeAds_ProctorIntegritySig",
            50,
            3,
            1.3,
            96.0,
            "ProctorIntegritySigInvariantAudit_focus_blur_count_Probe_092"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_093",
            "keystroke_entropy_failoverdrill",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "DistributedKV_ProctorIntegritySig",
            68,
            4,
            1.45,
            95.0,
            "ProctorIntegritySigFailoverDrill_keystroke_entropy_Probe_093"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_094",
            "similarity_moss_ast_productiontrace",
            "O_N_LINEAR_PROCTORINTEGRITYSIG",
            "CloudInfra_ProctorIntegritySig",
            100,
            5,
            1.6,
            90.3,
            "ProctorIntegritySigProductionTrace_similarity_moss_ast_Probe_094"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_095",
            "false_pos_guard_baseline",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "HyperScaleDB_ProctorIntegritySig",
            138,
            1,
            1.75,
            85.6,
            "ProctorIntegritySigBaseline_false_pos_guard_Probe_095"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_096",
            "paste_burst_ratio_streamingload",
            "O_N_SQRT_N_PROCTORINTEGRITYSIG",
            "DevProductivity_ProctorIntegritySig",
            180,
            2,
            1.9,
            79.7,
            "ProctorIntegritySigStreamingLoad_paste_burst_ratio_Probe_096"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_097",
            "focus_blur_count_scaleout",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "RealTimeAds_ProctorIntegritySig",
            250,
            3,
            2.05,
            71.0,
            "ProctorIntegritySigScaleOut_focus_blur_count_Probe_097"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_098",
            "keystroke_entropy_latencybudget",
            "O_1_CONST_PROCTORINTEGRITYSIG",
            "DistributedKV_ProctorIntegritySig",
            80,
            4,
            2.2,
            96.0,
            "ProctorIntegritySigLatencyBudget_keystroke_entropy_Probe_098"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_099",
            "similarity_moss_ast_memoryceiling",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "CloudInfra_ProctorIntegritySig",
            98,
            5,
            1.0,
            96.0,
            "ProctorIntegritySigMemoryCeiling_similarity_moss_ast_Probe_099"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_100",
            "false_pos_guard_regressioncheck",
            "O_N_LINEAR_PROCTORINTEGRITYSIG",
            "HyperScaleDB_ProctorIntegritySig",
            130,
            1,
            1.15,
            91.7,
            "ProctorIntegritySigRegressionCheck_false_pos_guard_Probe_100"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_paste_burst_ratio_101",
            "paste_burst_ratio_zerodowntime",
            "O_N_LOG_N_PROCTORINTEGRITYSIG",
            "DevProductivity_ProctorIntegritySig",
            168,
            2,
            1.3,
            87.0,
            "ProctorIntegritySigZeroDowntime_paste_burst_ratio_Probe_101"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_focus_blur_count_102",
            "focus_blur_count_staffreview",
            "O_N_SQRT_N_PROCTORINTEGRITYSIG",
            "RealTimeAds_ProctorIntegritySig",
            125,
            3,
            1.45,
            81.1,
            "ProctorIntegritySigStaffReview_focus_blur_count_Probe_102"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_keystroke_entropy_103",
            "keystroke_entropy_edgeboundary",
            "O_N_2_QUAD_PROCTORINTEGRITYSIG",
            "DistributedKV_ProctorIntegritySig",
            195,
            4,
            1.6,
            72.4,
            "ProctorIntegritySigEdgeBoundary_keystroke_entropy_Probe_103"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_similarity_moss_ast_104",
            "similarity_moss_ast_faultrecovery",
            "O_1_CONST_PROCTORINTEGRITYSIG",
            "CloudInfra_ProctorIntegritySig",
            25,
            5,
            1.75,
            91.0,
            "ProctorIntegritySigFaultRecovery_similarity_moss_ast_Probe_104"
        ));
        batch.add(new ProctorIntegritySigScenarioSpec(
            "proctor_integrity_sig_false_pos_guard_105",
            "false_pos_guard_shardrebalance",
            "O_LOG_N_PROCTORINTEGRITYSIG",
            "HyperScaleDB_ProctorIntegritySig",
            43,
            1,
            1.9,
            96.0,
            "ProctorIntegritySigShardRebalance_false_pos_guard_Probe_105"
        ));
        return batch;
    }

    public double computeProctorIntegritySigPasteBurstRatioMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ProctorIntegritySig.paste_burst_ratio");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeProctorIntegritySigFocusBlurCountMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ProctorIntegritySig.focus_blur_count");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeProctorIntegritySigKeystrokeEntropyMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ProctorIntegritySig.keystroke_entropy");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeProctorIntegritySigSimilarityMossAstMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ProctorIntegritySig.similarity_moss_ast");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeProctorIntegritySigFalsePosGuardMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for ProctorIntegritySig.false_pos_guard");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
