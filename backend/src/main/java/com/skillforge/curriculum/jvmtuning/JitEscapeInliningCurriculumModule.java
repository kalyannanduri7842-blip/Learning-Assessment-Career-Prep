package com.skillforge.curriculum.jvmtuning;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class JitEscapeInliningCurriculumModule {

    public record JitEscapeInliningScenarioSpec(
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

    public record JitEscapeInliningEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<JitEscapeInliningScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, JitEscapeInliningScenarioSpec> registryIndex = new LinkedHashMap<>();

    public JitEscapeInliningCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<JitEscapeInliningScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public JitEscapeInliningEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<JitEscapeInliningScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new JitEscapeInliningEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<JitEscapeInliningScenarioSpec> loadPhaseOneEntries() {
        List<JitEscapeInliningScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_001",
            "scalar_replacement_edgeboundary",
            "O_LOG_N_JITESCAPEINLINING",
            "CloudInfra_JitEscapeInlining",
            33,
            2,
            1.15,
            96.0,
            "JitEscapeInliningEdgeBoundary_scalar_replacement_Probe_001"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_002",
            "megamorphic_call_faultrecovery",
            "O_N_LINEAR_JITESCAPEINLINING",
            "HyperScaleDB_JitEscapeInlining",
            65,
            3,
            1.3,
            91.7,
            "JitEscapeInliningFaultRecovery_megamorphic_call_Probe_002"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_003",
            "c2_tier_compile_shardrebalance",
            "O_N_LOG_N_JITESCAPEINLINING",
            "DevProductivity_JitEscapeInlining",
            103,
            4,
            1.45,
            87.0,
            "JitEscapeInliningShardRebalance_c2_tier_compile_Probe_003"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_004",
            "branch_mispredict_lockcontention",
            "O_N_SQRT_N_JITESCAPEINLINING",
            "RealTimeAds_JitEscapeInlining",
            145,
            5,
            1.6,
            81.1,
            "JitEscapeInliningLockContention_branch_mispredict_Probe_004"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_005",
            "vector_intrinsics_invariantaudit",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "DistributedKV_JitEscapeInlining",
            215,
            1,
            1.75,
            72.4,
            "JitEscapeInliningInvariantAudit_vector_intrinsics_Probe_005"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_006",
            "scalar_replacement_failoverdrill",
            "O_1_CONST_JITESCAPEINLINING",
            "CloudInfra_JitEscapeInlining",
            45,
            2,
            1.9,
            91.0,
            "JitEscapeInliningFailoverDrill_scalar_replacement_Probe_006"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_007",
            "megamorphic_call_productiontrace",
            "O_LOG_N_JITESCAPEINLINING",
            "HyperScaleDB_JitEscapeInlining",
            63,
            3,
            2.05,
            96.0,
            "JitEscapeInliningProductionTrace_megamorphic_call_Probe_007"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_008",
            "c2_tier_compile_baseline",
            "O_N_LINEAR_JITESCAPEINLINING",
            "DevProductivity_JitEscapeInlining",
            95,
            4,
            2.2,
            93.1,
            "JitEscapeInliningBaseline_c2_tier_compile_Probe_008"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_009",
            "branch_mispredict_streamingload",
            "O_N_LOG_N_JITESCAPEINLINING",
            "RealTimeAds_JitEscapeInlining",
            133,
            5,
            1.0,
            88.4,
            "JitEscapeInliningStreamingLoad_branch_mispredict_Probe_009"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_010",
            "vector_intrinsics_scaleout",
            "O_N_SQRT_N_JITESCAPEINLINING",
            "DistributedKV_JitEscapeInlining",
            175,
            1,
            1.15,
            82.5,
            "JitEscapeInliningScaleOut_vector_intrinsics_Probe_010"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_011",
            "scalar_replacement_latencybudget",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "CloudInfra_JitEscapeInlining",
            245,
            2,
            1.3,
            73.8,
            "JitEscapeInliningLatencyBudget_scalar_replacement_Probe_011"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_012",
            "megamorphic_call_memoryceiling",
            "O_1_CONST_JITESCAPEINLINING",
            "HyperScaleDB_JitEscapeInlining",
            75,
            3,
            1.45,
            92.4,
            "JitEscapeInliningMemoryCeiling_megamorphic_call_Probe_012"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_013",
            "c2_tier_compile_regressioncheck",
            "O_LOG_N_JITESCAPEINLINING",
            "DevProductivity_JitEscapeInlining",
            93,
            4,
            1.6,
            89.4,
            "JitEscapeInliningRegressionCheck_c2_tier_compile_Probe_013"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_014",
            "branch_mispredict_zerodowntime",
            "O_N_LINEAR_JITESCAPEINLINING",
            "RealTimeAds_JitEscapeInlining",
            125,
            5,
            1.75,
            94.5,
            "JitEscapeInliningZeroDowntime_branch_mispredict_Probe_014"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_015",
            "vector_intrinsics_staffreview",
            "O_N_LOG_N_JITESCAPEINLINING",
            "DistributedKV_JitEscapeInlining",
            163,
            1,
            1.9,
            89.8,
            "JitEscapeInliningStaffReview_vector_intrinsics_Probe_015"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_016",
            "scalar_replacement_edgeboundary",
            "O_N_SQRT_N_JITESCAPEINLINING",
            "CloudInfra_JitEscapeInlining",
            205,
            2,
            2.05,
            83.9,
            "JitEscapeInliningEdgeBoundary_scalar_replacement_Probe_016"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_017",
            "megamorphic_call_faultrecovery",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "HyperScaleDB_JitEscapeInlining",
            190,
            3,
            2.2,
            75.2,
            "JitEscapeInliningFaultRecovery_megamorphic_call_Probe_017"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_018",
            "c2_tier_compile_shardrebalance",
            "O_1_CONST_JITESCAPEINLINING",
            "DevProductivity_JitEscapeInlining",
            20,
            4,
            1.0,
            93.8,
            "JitEscapeInliningShardRebalance_c2_tier_compile_Probe_018"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_019",
            "branch_mispredict_lockcontention",
            "O_LOG_N_JITESCAPEINLINING",
            "RealTimeAds_JitEscapeInlining",
            38,
            5,
            1.15,
            90.8,
            "JitEscapeInliningLockContention_branch_mispredict_Probe_019"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_020",
            "vector_intrinsics_invariantaudit",
            "O_N_LINEAR_JITESCAPEINLINING",
            "DistributedKV_JitEscapeInlining",
            70,
            1,
            1.3,
            86.1,
            "JitEscapeInliningInvariantAudit_vector_intrinsics_Probe_020"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_021",
            "scalar_replacement_failoverdrill",
            "O_N_LOG_N_JITESCAPEINLINING",
            "CloudInfra_JitEscapeInlining",
            108,
            2,
            1.45,
            91.2,
            "JitEscapeInliningFailoverDrill_scalar_replacement_Probe_021"
        ));
        return batch;
    }

    private static List<JitEscapeInliningScenarioSpec> loadPhaseTwoEntries() {
        List<JitEscapeInliningScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_022",
            "megamorphic_call_lockcontention",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "FinTechLedger_JitEscapeInlining",
            215,
            3,
            1.6,
            78.0,
            "JitEscapeInliningLockContention_megamorphic_call_Probe_022"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_023",
            "c2_tier_compile_invariantaudit",
            "O_1_CONST_JITESCAPEINLINING",
            "EdgeSecurity_JitEscapeInlining",
            45,
            4,
            1.75,
            96.0,
            "JitEscapeInliningInvariantAudit_c2_tier_compile_Probe_023"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_024",
            "branch_mispredict_failoverdrill",
            "O_LOG_N_JITESCAPEINLINING",
            "CorePlatform_JitEscapeInlining",
            63,
            5,
            1.9,
            93.6,
            "JitEscapeInliningFailoverDrill_branch_mispredict_Probe_024"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_025",
            "vector_intrinsics_productiontrace",
            "O_N_LINEAR_JITESCAPEINLINING",
            "AutonomousML_JitEscapeInlining",
            95,
            1,
            2.05,
            88.9,
            "JitEscapeInliningProductionTrace_vector_intrinsics_Probe_025"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_026",
            "scalar_replacement_baseline",
            "O_N_LOG_N_JITESCAPEINLINING",
            "StreamIngest_JitEscapeInlining",
            133,
            2,
            2.2,
            84.2,
            "JitEscapeInliningBaseline_scalar_replacement_Probe_026"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_027",
            "megamorphic_call_streamingload",
            "O_N_SQRT_N_JITESCAPEINLINING",
            "FinTechLedger_JitEscapeInlining",
            175,
            3,
            1.0,
            78.3,
            "JitEscapeInliningStreamingLoad_megamorphic_call_Probe_027"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_028",
            "c2_tier_compile_scaleout",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "EdgeSecurity_JitEscapeInlining",
            245,
            4,
            1.15,
            79.4,
            "JitEscapeInliningScaleOut_c2_tier_compile_Probe_028"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_029",
            "branch_mispredict_latencybudget",
            "O_1_CONST_JITESCAPEINLINING",
            "CorePlatform_JitEscapeInlining",
            75,
            5,
            1.3,
            96.0,
            "JitEscapeInliningLatencyBudget_branch_mispredict_Probe_029"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_030",
            "vector_intrinsics_memoryceiling",
            "O_LOG_N_JITESCAPEINLINING",
            "AutonomousML_JitEscapeInlining",
            93,
            1,
            1.45,
            95.0,
            "JitEscapeInliningMemoryCeiling_vector_intrinsics_Probe_030"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_031",
            "scalar_replacement_regressioncheck",
            "O_N_LINEAR_JITESCAPEINLINING",
            "StreamIngest_JitEscapeInlining",
            125,
            2,
            1.6,
            90.3,
            "JitEscapeInliningRegressionCheck_scalar_replacement_Probe_031"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_032",
            "megamorphic_call_zerodowntime",
            "O_N_LOG_N_JITESCAPEINLINING",
            "FinTechLedger_JitEscapeInlining",
            163,
            3,
            1.75,
            85.6,
            "JitEscapeInliningZeroDowntime_megamorphic_call_Probe_032"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_033",
            "c2_tier_compile_staffreview",
            "O_N_SQRT_N_JITESCAPEINLINING",
            "EdgeSecurity_JitEscapeInlining",
            205,
            4,
            1.9,
            79.7,
            "JitEscapeInliningStaffReview_c2_tier_compile_Probe_033"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_034",
            "branch_mispredict_edgeboundary",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "CorePlatform_JitEscapeInlining",
            190,
            5,
            2.05,
            71.0,
            "JitEscapeInliningEdgeBoundary_branch_mispredict_Probe_034"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_035",
            "vector_intrinsics_faultrecovery",
            "O_1_CONST_JITESCAPEINLINING",
            "AutonomousML_JitEscapeInlining",
            20,
            1,
            2.2,
            96.0,
            "JitEscapeInliningFaultRecovery_vector_intrinsics_Probe_035"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_036",
            "scalar_replacement_shardrebalance",
            "O_LOG_N_JITESCAPEINLINING",
            "StreamIngest_JitEscapeInlining",
            38,
            2,
            1.0,
            96.0,
            "JitEscapeInliningShardRebalance_scalar_replacement_Probe_036"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_037",
            "megamorphic_call_lockcontention",
            "O_N_LINEAR_JITESCAPEINLINING",
            "FinTechLedger_JitEscapeInlining",
            70,
            3,
            1.15,
            91.7,
            "JitEscapeInliningLockContention_megamorphic_call_Probe_037"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_038",
            "c2_tier_compile_invariantaudit",
            "O_N_LOG_N_JITESCAPEINLINING",
            "EdgeSecurity_JitEscapeInlining",
            108,
            4,
            1.3,
            87.0,
            "JitEscapeInliningInvariantAudit_c2_tier_compile_Probe_038"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_039",
            "branch_mispredict_failoverdrill",
            "O_N_SQRT_N_JITESCAPEINLINING",
            "CorePlatform_JitEscapeInlining",
            150,
            5,
            1.45,
            81.1,
            "JitEscapeInliningFailoverDrill_branch_mispredict_Probe_039"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_040",
            "vector_intrinsics_productiontrace",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "AutonomousML_JitEscapeInlining",
            220,
            1,
            1.6,
            72.4,
            "JitEscapeInliningProductionTrace_vector_intrinsics_Probe_040"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_041",
            "scalar_replacement_baseline",
            "O_1_CONST_JITESCAPEINLINING",
            "StreamIngest_JitEscapeInlining",
            50,
            2,
            1.75,
            91.0,
            "JitEscapeInliningBaseline_scalar_replacement_Probe_041"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_042",
            "megamorphic_call_streamingload",
            "O_LOG_N_JITESCAPEINLINING",
            "FinTechLedger_JitEscapeInlining",
            68,
            3,
            1.9,
            96.0,
            "JitEscapeInliningStreamingLoad_megamorphic_call_Probe_042"
        ));
        return batch;
    }

    private static List<JitEscapeInliningScenarioSpec> loadPhaseThreeEntries() {
        List<JitEscapeInliningScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_043",
            "c2_tier_compile_productiontrace",
            "O_N_LOG_N_JITESCAPEINLINING",
            "RealTimeAds_JitEscapeInlining",
            133,
            4,
            2.05,
            89.8,
            "JitEscapeInliningProductionTrace_c2_tier_compile_Probe_043"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_044",
            "branch_mispredict_baseline",
            "O_N_SQRT_N_JITESCAPEINLINING",
            "DistributedKV_JitEscapeInlining",
            175,
            5,
            2.2,
            83.9,
            "JitEscapeInliningBaseline_branch_mispredict_Probe_044"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_045",
            "vector_intrinsics_streamingload",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "CloudInfra_JitEscapeInlining",
            245,
            1,
            1.0,
            75.2,
            "JitEscapeInliningStreamingLoad_vector_intrinsics_Probe_045"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_046",
            "scalar_replacement_scaleout",
            "O_1_CONST_JITESCAPEINLINING",
            "HyperScaleDB_JitEscapeInlining",
            75,
            2,
            1.15,
            93.8,
            "JitEscapeInliningScaleOut_scalar_replacement_Probe_046"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_047",
            "megamorphic_call_latencybudget",
            "O_LOG_N_JITESCAPEINLINING",
            "DevProductivity_JitEscapeInlining",
            93,
            3,
            1.3,
            90.8,
            "JitEscapeInliningLatencyBudget_megamorphic_call_Probe_047"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_048",
            "c2_tier_compile_memoryceiling",
            "O_N_LINEAR_JITESCAPEINLINING",
            "RealTimeAds_JitEscapeInlining",
            125,
            4,
            1.45,
            86.1,
            "JitEscapeInliningMemoryCeiling_c2_tier_compile_Probe_048"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_049",
            "branch_mispredict_regressioncheck",
            "O_N_LOG_N_JITESCAPEINLINING",
            "DistributedKV_JitEscapeInlining",
            163,
            5,
            1.6,
            91.2,
            "JitEscapeInliningRegressionCheck_branch_mispredict_Probe_049"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_050",
            "vector_intrinsics_zerodowntime",
            "O_N_SQRT_N_JITESCAPEINLINING",
            "CloudInfra_JitEscapeInlining",
            205,
            1,
            1.75,
            85.3,
            "JitEscapeInliningZeroDowntime_vector_intrinsics_Probe_050"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_051",
            "scalar_replacement_staffreview",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "HyperScaleDB_JitEscapeInlining",
            190,
            2,
            1.9,
            76.6,
            "JitEscapeInliningStaffReview_scalar_replacement_Probe_051"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_052",
            "megamorphic_call_edgeboundary",
            "O_1_CONST_JITESCAPEINLINING",
            "DevProductivity_JitEscapeInlining",
            20,
            3,
            2.05,
            95.2,
            "JitEscapeInliningEdgeBoundary_megamorphic_call_Probe_052"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_053",
            "c2_tier_compile_faultrecovery",
            "O_LOG_N_JITESCAPEINLINING",
            "RealTimeAds_JitEscapeInlining",
            38,
            4,
            2.2,
            92.2,
            "JitEscapeInliningFaultRecovery_c2_tier_compile_Probe_053"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_054",
            "branch_mispredict_shardrebalance",
            "O_N_LINEAR_JITESCAPEINLINING",
            "DistributedKV_JitEscapeInlining",
            70,
            5,
            1.0,
            87.5,
            "JitEscapeInliningShardRebalance_branch_mispredict_Probe_054"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_055",
            "vector_intrinsics_lockcontention",
            "O_N_LOG_N_JITESCAPEINLINING",
            "CloudInfra_JitEscapeInlining",
            108,
            1,
            1.15,
            82.8,
            "JitEscapeInliningLockContention_vector_intrinsics_Probe_055"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_056",
            "scalar_replacement_invariantaudit",
            "O_N_SQRT_N_JITESCAPEINLINING",
            "HyperScaleDB_JitEscapeInlining",
            150,
            2,
            1.3,
            86.7,
            "JitEscapeInliningInvariantAudit_scalar_replacement_Probe_056"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_057",
            "megamorphic_call_failoverdrill",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "DevProductivity_JitEscapeInlining",
            220,
            3,
            1.45,
            78.0,
            "JitEscapeInliningFailoverDrill_megamorphic_call_Probe_057"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_058",
            "c2_tier_compile_productiontrace",
            "O_1_CONST_JITESCAPEINLINING",
            "RealTimeAds_JitEscapeInlining",
            50,
            4,
            1.6,
            96.0,
            "JitEscapeInliningProductionTrace_c2_tier_compile_Probe_058"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_059",
            "branch_mispredict_baseline",
            "O_LOG_N_JITESCAPEINLINING",
            "DistributedKV_JitEscapeInlining",
            68,
            5,
            1.75,
            93.6,
            "JitEscapeInliningBaseline_branch_mispredict_Probe_059"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_060",
            "vector_intrinsics_streamingload",
            "O_N_LINEAR_JITESCAPEINLINING",
            "CloudInfra_JitEscapeInlining",
            100,
            1,
            1.9,
            88.9,
            "JitEscapeInliningStreamingLoad_vector_intrinsics_Probe_060"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_061",
            "scalar_replacement_scaleout",
            "O_N_LOG_N_JITESCAPEINLINING",
            "HyperScaleDB_JitEscapeInlining",
            138,
            2,
            2.05,
            84.2,
            "JitEscapeInliningScaleOut_scalar_replacement_Probe_061"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_062",
            "megamorphic_call_latencybudget",
            "O_N_SQRT_N_JITESCAPEINLINING",
            "DevProductivity_JitEscapeInlining",
            180,
            3,
            2.2,
            78.3,
            "JitEscapeInliningLatencyBudget_megamorphic_call_Probe_062"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_063",
            "c2_tier_compile_memoryceiling",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "RealTimeAds_JitEscapeInlining",
            250,
            4,
            1.0,
            79.4,
            "JitEscapeInliningMemoryCeiling_c2_tier_compile_Probe_063"
        ));
        return batch;
    }

    private static List<JitEscapeInliningScenarioSpec> loadPhaseFourEntries() {
        List<JitEscapeInliningScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_064",
            "branch_mispredict_scaleout",
            "O_LOG_N_JITESCAPEINLINING",
            "AutonomousML_JitEscapeInlining",
            93,
            5,
            1.15,
            96.0,
            "JitEscapeInliningScaleOut_branch_mispredict_Probe_064"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_065",
            "vector_intrinsics_latencybudget",
            "O_N_LINEAR_JITESCAPEINLINING",
            "StreamIngest_JitEscapeInlining",
            125,
            1,
            1.3,
            91.7,
            "JitEscapeInliningLatencyBudget_vector_intrinsics_Probe_065"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_066",
            "scalar_replacement_memoryceiling",
            "O_N_LOG_N_JITESCAPEINLINING",
            "FinTechLedger_JitEscapeInlining",
            163,
            2,
            1.45,
            87.0,
            "JitEscapeInliningMemoryCeiling_scalar_replacement_Probe_066"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_067",
            "megamorphic_call_regressioncheck",
            "O_N_SQRT_N_JITESCAPEINLINING",
            "EdgeSecurity_JitEscapeInlining",
            205,
            3,
            1.6,
            81.1,
            "JitEscapeInliningRegressionCheck_megamorphic_call_Probe_067"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_068",
            "c2_tier_compile_zerodowntime",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "CorePlatform_JitEscapeInlining",
            190,
            4,
            1.75,
            72.4,
            "JitEscapeInliningZeroDowntime_c2_tier_compile_Probe_068"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_069",
            "branch_mispredict_staffreview",
            "O_1_CONST_JITESCAPEINLINING",
            "AutonomousML_JitEscapeInlining",
            20,
            5,
            1.9,
            91.0,
            "JitEscapeInliningStaffReview_branch_mispredict_Probe_069"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_070",
            "vector_intrinsics_edgeboundary",
            "O_LOG_N_JITESCAPEINLINING",
            "StreamIngest_JitEscapeInlining",
            38,
            1,
            2.05,
            96.0,
            "JitEscapeInliningEdgeBoundary_vector_intrinsics_Probe_070"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_071",
            "scalar_replacement_faultrecovery",
            "O_N_LINEAR_JITESCAPEINLINING",
            "FinTechLedger_JitEscapeInlining",
            70,
            2,
            2.2,
            93.1,
            "JitEscapeInliningFaultRecovery_scalar_replacement_Probe_071"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_072",
            "megamorphic_call_shardrebalance",
            "O_N_LOG_N_JITESCAPEINLINING",
            "EdgeSecurity_JitEscapeInlining",
            108,
            3,
            1.0,
            88.4,
            "JitEscapeInliningShardRebalance_megamorphic_call_Probe_072"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_073",
            "c2_tier_compile_lockcontention",
            "O_N_SQRT_N_JITESCAPEINLINING",
            "CorePlatform_JitEscapeInlining",
            150,
            4,
            1.15,
            82.5,
            "JitEscapeInliningLockContention_c2_tier_compile_Probe_073"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_074",
            "branch_mispredict_invariantaudit",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "AutonomousML_JitEscapeInlining",
            220,
            5,
            1.3,
            73.8,
            "JitEscapeInliningInvariantAudit_branch_mispredict_Probe_074"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_075",
            "vector_intrinsics_failoverdrill",
            "O_1_CONST_JITESCAPEINLINING",
            "StreamIngest_JitEscapeInlining",
            50,
            1,
            1.45,
            92.4,
            "JitEscapeInliningFailoverDrill_vector_intrinsics_Probe_075"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_076",
            "scalar_replacement_productiontrace",
            "O_LOG_N_JITESCAPEINLINING",
            "FinTechLedger_JitEscapeInlining",
            68,
            2,
            1.6,
            89.4,
            "JitEscapeInliningProductionTrace_scalar_replacement_Probe_076"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_077",
            "megamorphic_call_baseline",
            "O_N_LINEAR_JITESCAPEINLINING",
            "EdgeSecurity_JitEscapeInlining",
            100,
            3,
            1.75,
            94.5,
            "JitEscapeInliningBaseline_megamorphic_call_Probe_077"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_078",
            "c2_tier_compile_streamingload",
            "O_N_LOG_N_JITESCAPEINLINING",
            "CorePlatform_JitEscapeInlining",
            138,
            4,
            1.9,
            89.8,
            "JitEscapeInliningStreamingLoad_c2_tier_compile_Probe_078"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_079",
            "branch_mispredict_scaleout",
            "O_N_SQRT_N_JITESCAPEINLINING",
            "AutonomousML_JitEscapeInlining",
            180,
            5,
            2.05,
            83.9,
            "JitEscapeInliningScaleOut_branch_mispredict_Probe_079"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_080",
            "vector_intrinsics_latencybudget",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "StreamIngest_JitEscapeInlining",
            250,
            1,
            2.2,
            75.2,
            "JitEscapeInliningLatencyBudget_vector_intrinsics_Probe_080"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_081",
            "scalar_replacement_memoryceiling",
            "O_1_CONST_JITESCAPEINLINING",
            "FinTechLedger_JitEscapeInlining",
            80,
            2,
            1.0,
            93.8,
            "JitEscapeInliningMemoryCeiling_scalar_replacement_Probe_081"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_082",
            "megamorphic_call_regressioncheck",
            "O_LOG_N_JITESCAPEINLINING",
            "EdgeSecurity_JitEscapeInlining",
            98,
            3,
            1.15,
            90.8,
            "JitEscapeInliningRegressionCheck_megamorphic_call_Probe_082"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_083",
            "c2_tier_compile_zerodowntime",
            "O_N_LINEAR_JITESCAPEINLINING",
            "CorePlatform_JitEscapeInlining",
            130,
            4,
            1.3,
            86.1,
            "JitEscapeInliningZeroDowntime_c2_tier_compile_Probe_083"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_084",
            "branch_mispredict_staffreview",
            "O_N_LOG_N_JITESCAPEINLINING",
            "AutonomousML_JitEscapeInlining",
            168,
            5,
            1.45,
            91.2,
            "JitEscapeInliningStaffReview_branch_mispredict_Probe_084"
        ));
        return batch;
    }

    private static List<JitEscapeInliningScenarioSpec> loadPhaseFiveEntries() {
        List<JitEscapeInliningScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_085",
            "vector_intrinsics_regressioncheck",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "HyperScaleDB_JitEscapeInlining",
            190,
            1,
            1.6,
            78.0,
            "JitEscapeInliningRegressionCheck_vector_intrinsics_Probe_085"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_086",
            "scalar_replacement_zerodowntime",
            "O_1_CONST_JITESCAPEINLINING",
            "DevProductivity_JitEscapeInlining",
            20,
            2,
            1.75,
            96.0,
            "JitEscapeInliningZeroDowntime_scalar_replacement_Probe_086"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_087",
            "megamorphic_call_staffreview",
            "O_LOG_N_JITESCAPEINLINING",
            "RealTimeAds_JitEscapeInlining",
            38,
            3,
            1.9,
            93.6,
            "JitEscapeInliningStaffReview_megamorphic_call_Probe_087"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_088",
            "c2_tier_compile_edgeboundary",
            "O_N_LINEAR_JITESCAPEINLINING",
            "DistributedKV_JitEscapeInlining",
            70,
            4,
            2.05,
            88.9,
            "JitEscapeInliningEdgeBoundary_c2_tier_compile_Probe_088"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_089",
            "branch_mispredict_faultrecovery",
            "O_N_LOG_N_JITESCAPEINLINING",
            "CloudInfra_JitEscapeInlining",
            108,
            5,
            2.2,
            84.2,
            "JitEscapeInliningFaultRecovery_branch_mispredict_Probe_089"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_090",
            "vector_intrinsics_shardrebalance",
            "O_N_SQRT_N_JITESCAPEINLINING",
            "HyperScaleDB_JitEscapeInlining",
            150,
            1,
            1.0,
            78.3,
            "JitEscapeInliningShardRebalance_vector_intrinsics_Probe_090"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_091",
            "scalar_replacement_lockcontention",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "DevProductivity_JitEscapeInlining",
            220,
            2,
            1.15,
            79.4,
            "JitEscapeInliningLockContention_scalar_replacement_Probe_091"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_092",
            "megamorphic_call_invariantaudit",
            "O_1_CONST_JITESCAPEINLINING",
            "RealTimeAds_JitEscapeInlining",
            50,
            3,
            1.3,
            96.0,
            "JitEscapeInliningInvariantAudit_megamorphic_call_Probe_092"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_093",
            "c2_tier_compile_failoverdrill",
            "O_LOG_N_JITESCAPEINLINING",
            "DistributedKV_JitEscapeInlining",
            68,
            4,
            1.45,
            95.0,
            "JitEscapeInliningFailoverDrill_c2_tier_compile_Probe_093"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_094",
            "branch_mispredict_productiontrace",
            "O_N_LINEAR_JITESCAPEINLINING",
            "CloudInfra_JitEscapeInlining",
            100,
            5,
            1.6,
            90.3,
            "JitEscapeInliningProductionTrace_branch_mispredict_Probe_094"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_095",
            "vector_intrinsics_baseline",
            "O_N_LOG_N_JITESCAPEINLINING",
            "HyperScaleDB_JitEscapeInlining",
            138,
            1,
            1.75,
            85.6,
            "JitEscapeInliningBaseline_vector_intrinsics_Probe_095"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_096",
            "scalar_replacement_streamingload",
            "O_N_SQRT_N_JITESCAPEINLINING",
            "DevProductivity_JitEscapeInlining",
            180,
            2,
            1.9,
            79.7,
            "JitEscapeInliningStreamingLoad_scalar_replacement_Probe_096"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_097",
            "megamorphic_call_scaleout",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "RealTimeAds_JitEscapeInlining",
            250,
            3,
            2.05,
            71.0,
            "JitEscapeInliningScaleOut_megamorphic_call_Probe_097"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_098",
            "c2_tier_compile_latencybudget",
            "O_1_CONST_JITESCAPEINLINING",
            "DistributedKV_JitEscapeInlining",
            80,
            4,
            2.2,
            96.0,
            "JitEscapeInliningLatencyBudget_c2_tier_compile_Probe_098"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_099",
            "branch_mispredict_memoryceiling",
            "O_LOG_N_JITESCAPEINLINING",
            "CloudInfra_JitEscapeInlining",
            98,
            5,
            1.0,
            96.0,
            "JitEscapeInliningMemoryCeiling_branch_mispredict_Probe_099"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_100",
            "vector_intrinsics_regressioncheck",
            "O_N_LINEAR_JITESCAPEINLINING",
            "HyperScaleDB_JitEscapeInlining",
            130,
            1,
            1.15,
            91.7,
            "JitEscapeInliningRegressionCheck_vector_intrinsics_Probe_100"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_scalar_replacement_101",
            "scalar_replacement_zerodowntime",
            "O_N_LOG_N_JITESCAPEINLINING",
            "DevProductivity_JitEscapeInlining",
            168,
            2,
            1.3,
            87.0,
            "JitEscapeInliningZeroDowntime_scalar_replacement_Probe_101"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_megamorphic_call_102",
            "megamorphic_call_staffreview",
            "O_N_SQRT_N_JITESCAPEINLINING",
            "RealTimeAds_JitEscapeInlining",
            125,
            3,
            1.45,
            81.1,
            "JitEscapeInliningStaffReview_megamorphic_call_Probe_102"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_c2_tier_compile_103",
            "c2_tier_compile_edgeboundary",
            "O_N_2_QUAD_JITESCAPEINLINING",
            "DistributedKV_JitEscapeInlining",
            195,
            4,
            1.6,
            72.4,
            "JitEscapeInliningEdgeBoundary_c2_tier_compile_Probe_103"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_branch_mispredict_104",
            "branch_mispredict_faultrecovery",
            "O_1_CONST_JITESCAPEINLINING",
            "CloudInfra_JitEscapeInlining",
            25,
            5,
            1.75,
            91.0,
            "JitEscapeInliningFaultRecovery_branch_mispredict_Probe_104"
        ));
        batch.add(new JitEscapeInliningScenarioSpec(
            "jit_escape_inlining_vector_intrinsics_105",
            "vector_intrinsics_shardrebalance",
            "O_LOG_N_JITESCAPEINLINING",
            "HyperScaleDB_JitEscapeInlining",
            43,
            1,
            1.9,
            96.0,
            "JitEscapeInliningShardRebalance_vector_intrinsics_Probe_105"
        ));
        return batch;
    }

    public double computeJitEscapeInliningScalarReplacementMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for JitEscapeInlining.scalar_replacement");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeJitEscapeInliningMegamorphicCallMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for JitEscapeInlining.megamorphic_call");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeJitEscapeInliningC2TierCompileMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for JitEscapeInlining.c2_tier_compile");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeJitEscapeInliningBranchMispredictMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for JitEscapeInlining.branch_mispredict");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeJitEscapeInliningVectorIntrinsicsMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for JitEscapeInlining.vector_intrinsics");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
