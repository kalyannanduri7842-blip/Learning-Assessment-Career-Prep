package com.skillforge.curriculum.javaconcurrency;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class LockfreeCasAbaCurriculumModule {

    public record LockfreeCasAbaScenarioSpec(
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

    public record LockfreeCasAbaEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<LockfreeCasAbaScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, LockfreeCasAbaScenarioSpec> registryIndex = new LinkedHashMap<>();

    public LockfreeCasAbaCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<LockfreeCasAbaScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public LockfreeCasAbaEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<LockfreeCasAbaScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new LockfreeCasAbaEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<LockfreeCasAbaScenarioSpec> loadPhaseOneEntries() {
        List<LockfreeCasAbaScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_001",
            "atomic_stamped_edgeboundary",
            "O_LOG_N_LOCKFREECASABA",
            "CloudInfra_LockfreeCasAba",
            33,
            2,
            1.15,
            96.0,
            "LockfreeCasAbaEdgeBoundary_atomic_stamped_Probe_001"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_002",
            "memory_fence_hb_faultrecovery",
            "O_N_LINEAR_LOCKFREECASABA",
            "HyperScaleDB_LockfreeCasAba",
            65,
            3,
            1.3,
            91.7,
            "LockfreeCasAbaFaultRecovery_memory_fence_hb_Probe_002"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_003",
            "volatile_publish_shardrebalance",
            "O_N_LOG_N_LOCKFREECASABA",
            "DevProductivity_LockfreeCasAba",
            103,
            4,
            1.45,
            87.0,
            "LockfreeCasAbaShardRebalance_volatile_publish_Probe_003"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_004",
            "varhandle_acquire_lockcontention",
            "O_N_SQRT_N_LOCKFREECASABA",
            "RealTimeAds_LockfreeCasAba",
            145,
            5,
            1.6,
            81.1,
            "LockfreeCasAbaLockContention_varhandle_acquire_Probe_004"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_005",
            "false_sharing_pad_invariantaudit",
            "O_N_2_QUAD_LOCKFREECASABA",
            "DistributedKV_LockfreeCasAba",
            215,
            1,
            1.75,
            72.4,
            "LockfreeCasAbaInvariantAudit_false_sharing_pad_Probe_005"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_006",
            "atomic_stamped_failoverdrill",
            "O_1_CONST_LOCKFREECASABA",
            "CloudInfra_LockfreeCasAba",
            45,
            2,
            1.9,
            91.0,
            "LockfreeCasAbaFailoverDrill_atomic_stamped_Probe_006"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_007",
            "memory_fence_hb_productiontrace",
            "O_LOG_N_LOCKFREECASABA",
            "HyperScaleDB_LockfreeCasAba",
            63,
            3,
            2.05,
            96.0,
            "LockfreeCasAbaProductionTrace_memory_fence_hb_Probe_007"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_008",
            "volatile_publish_baseline",
            "O_N_LINEAR_LOCKFREECASABA",
            "DevProductivity_LockfreeCasAba",
            95,
            4,
            2.2,
            93.1,
            "LockfreeCasAbaBaseline_volatile_publish_Probe_008"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_009",
            "varhandle_acquire_streamingload",
            "O_N_LOG_N_LOCKFREECASABA",
            "RealTimeAds_LockfreeCasAba",
            133,
            5,
            1.0,
            88.4,
            "LockfreeCasAbaStreamingLoad_varhandle_acquire_Probe_009"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_010",
            "false_sharing_pad_scaleout",
            "O_N_SQRT_N_LOCKFREECASABA",
            "DistributedKV_LockfreeCasAba",
            175,
            1,
            1.15,
            82.5,
            "LockfreeCasAbaScaleOut_false_sharing_pad_Probe_010"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_011",
            "atomic_stamped_latencybudget",
            "O_N_2_QUAD_LOCKFREECASABA",
            "CloudInfra_LockfreeCasAba",
            245,
            2,
            1.3,
            73.8,
            "LockfreeCasAbaLatencyBudget_atomic_stamped_Probe_011"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_012",
            "memory_fence_hb_memoryceiling",
            "O_1_CONST_LOCKFREECASABA",
            "HyperScaleDB_LockfreeCasAba",
            75,
            3,
            1.45,
            92.4,
            "LockfreeCasAbaMemoryCeiling_memory_fence_hb_Probe_012"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_013",
            "volatile_publish_regressioncheck",
            "O_LOG_N_LOCKFREECASABA",
            "DevProductivity_LockfreeCasAba",
            93,
            4,
            1.6,
            89.4,
            "LockfreeCasAbaRegressionCheck_volatile_publish_Probe_013"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_014",
            "varhandle_acquire_zerodowntime",
            "O_N_LINEAR_LOCKFREECASABA",
            "RealTimeAds_LockfreeCasAba",
            125,
            5,
            1.75,
            94.5,
            "LockfreeCasAbaZeroDowntime_varhandle_acquire_Probe_014"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_015",
            "false_sharing_pad_staffreview",
            "O_N_LOG_N_LOCKFREECASABA",
            "DistributedKV_LockfreeCasAba",
            163,
            1,
            1.9,
            89.8,
            "LockfreeCasAbaStaffReview_false_sharing_pad_Probe_015"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_016",
            "atomic_stamped_edgeboundary",
            "O_N_SQRT_N_LOCKFREECASABA",
            "CloudInfra_LockfreeCasAba",
            205,
            2,
            2.05,
            83.9,
            "LockfreeCasAbaEdgeBoundary_atomic_stamped_Probe_016"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_017",
            "memory_fence_hb_faultrecovery",
            "O_N_2_QUAD_LOCKFREECASABA",
            "HyperScaleDB_LockfreeCasAba",
            190,
            3,
            2.2,
            75.2,
            "LockfreeCasAbaFaultRecovery_memory_fence_hb_Probe_017"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_018",
            "volatile_publish_shardrebalance",
            "O_1_CONST_LOCKFREECASABA",
            "DevProductivity_LockfreeCasAba",
            20,
            4,
            1.0,
            93.8,
            "LockfreeCasAbaShardRebalance_volatile_publish_Probe_018"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_019",
            "varhandle_acquire_lockcontention",
            "O_LOG_N_LOCKFREECASABA",
            "RealTimeAds_LockfreeCasAba",
            38,
            5,
            1.15,
            90.8,
            "LockfreeCasAbaLockContention_varhandle_acquire_Probe_019"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_020",
            "false_sharing_pad_invariantaudit",
            "O_N_LINEAR_LOCKFREECASABA",
            "DistributedKV_LockfreeCasAba",
            70,
            1,
            1.3,
            86.1,
            "LockfreeCasAbaInvariantAudit_false_sharing_pad_Probe_020"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_021",
            "atomic_stamped_failoverdrill",
            "O_N_LOG_N_LOCKFREECASABA",
            "CloudInfra_LockfreeCasAba",
            108,
            2,
            1.45,
            91.2,
            "LockfreeCasAbaFailoverDrill_atomic_stamped_Probe_021"
        ));
        return batch;
    }

    private static List<LockfreeCasAbaScenarioSpec> loadPhaseTwoEntries() {
        List<LockfreeCasAbaScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_022",
            "memory_fence_hb_lockcontention",
            "O_N_2_QUAD_LOCKFREECASABA",
            "FinTechLedger_LockfreeCasAba",
            215,
            3,
            1.6,
            78.0,
            "LockfreeCasAbaLockContention_memory_fence_hb_Probe_022"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_023",
            "volatile_publish_invariantaudit",
            "O_1_CONST_LOCKFREECASABA",
            "EdgeSecurity_LockfreeCasAba",
            45,
            4,
            1.75,
            96.0,
            "LockfreeCasAbaInvariantAudit_volatile_publish_Probe_023"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_024",
            "varhandle_acquire_failoverdrill",
            "O_LOG_N_LOCKFREECASABA",
            "CorePlatform_LockfreeCasAba",
            63,
            5,
            1.9,
            93.6,
            "LockfreeCasAbaFailoverDrill_varhandle_acquire_Probe_024"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_025",
            "false_sharing_pad_productiontrace",
            "O_N_LINEAR_LOCKFREECASABA",
            "AutonomousML_LockfreeCasAba",
            95,
            1,
            2.05,
            88.9,
            "LockfreeCasAbaProductionTrace_false_sharing_pad_Probe_025"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_026",
            "atomic_stamped_baseline",
            "O_N_LOG_N_LOCKFREECASABA",
            "StreamIngest_LockfreeCasAba",
            133,
            2,
            2.2,
            84.2,
            "LockfreeCasAbaBaseline_atomic_stamped_Probe_026"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_027",
            "memory_fence_hb_streamingload",
            "O_N_SQRT_N_LOCKFREECASABA",
            "FinTechLedger_LockfreeCasAba",
            175,
            3,
            1.0,
            78.3,
            "LockfreeCasAbaStreamingLoad_memory_fence_hb_Probe_027"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_028",
            "volatile_publish_scaleout",
            "O_N_2_QUAD_LOCKFREECASABA",
            "EdgeSecurity_LockfreeCasAba",
            245,
            4,
            1.15,
            79.4,
            "LockfreeCasAbaScaleOut_volatile_publish_Probe_028"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_029",
            "varhandle_acquire_latencybudget",
            "O_1_CONST_LOCKFREECASABA",
            "CorePlatform_LockfreeCasAba",
            75,
            5,
            1.3,
            96.0,
            "LockfreeCasAbaLatencyBudget_varhandle_acquire_Probe_029"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_030",
            "false_sharing_pad_memoryceiling",
            "O_LOG_N_LOCKFREECASABA",
            "AutonomousML_LockfreeCasAba",
            93,
            1,
            1.45,
            95.0,
            "LockfreeCasAbaMemoryCeiling_false_sharing_pad_Probe_030"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_031",
            "atomic_stamped_regressioncheck",
            "O_N_LINEAR_LOCKFREECASABA",
            "StreamIngest_LockfreeCasAba",
            125,
            2,
            1.6,
            90.3,
            "LockfreeCasAbaRegressionCheck_atomic_stamped_Probe_031"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_032",
            "memory_fence_hb_zerodowntime",
            "O_N_LOG_N_LOCKFREECASABA",
            "FinTechLedger_LockfreeCasAba",
            163,
            3,
            1.75,
            85.6,
            "LockfreeCasAbaZeroDowntime_memory_fence_hb_Probe_032"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_033",
            "volatile_publish_staffreview",
            "O_N_SQRT_N_LOCKFREECASABA",
            "EdgeSecurity_LockfreeCasAba",
            205,
            4,
            1.9,
            79.7,
            "LockfreeCasAbaStaffReview_volatile_publish_Probe_033"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_034",
            "varhandle_acquire_edgeboundary",
            "O_N_2_QUAD_LOCKFREECASABA",
            "CorePlatform_LockfreeCasAba",
            190,
            5,
            2.05,
            71.0,
            "LockfreeCasAbaEdgeBoundary_varhandle_acquire_Probe_034"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_035",
            "false_sharing_pad_faultrecovery",
            "O_1_CONST_LOCKFREECASABA",
            "AutonomousML_LockfreeCasAba",
            20,
            1,
            2.2,
            96.0,
            "LockfreeCasAbaFaultRecovery_false_sharing_pad_Probe_035"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_036",
            "atomic_stamped_shardrebalance",
            "O_LOG_N_LOCKFREECASABA",
            "StreamIngest_LockfreeCasAba",
            38,
            2,
            1.0,
            96.0,
            "LockfreeCasAbaShardRebalance_atomic_stamped_Probe_036"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_037",
            "memory_fence_hb_lockcontention",
            "O_N_LINEAR_LOCKFREECASABA",
            "FinTechLedger_LockfreeCasAba",
            70,
            3,
            1.15,
            91.7,
            "LockfreeCasAbaLockContention_memory_fence_hb_Probe_037"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_038",
            "volatile_publish_invariantaudit",
            "O_N_LOG_N_LOCKFREECASABA",
            "EdgeSecurity_LockfreeCasAba",
            108,
            4,
            1.3,
            87.0,
            "LockfreeCasAbaInvariantAudit_volatile_publish_Probe_038"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_039",
            "varhandle_acquire_failoverdrill",
            "O_N_SQRT_N_LOCKFREECASABA",
            "CorePlatform_LockfreeCasAba",
            150,
            5,
            1.45,
            81.1,
            "LockfreeCasAbaFailoverDrill_varhandle_acquire_Probe_039"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_040",
            "false_sharing_pad_productiontrace",
            "O_N_2_QUAD_LOCKFREECASABA",
            "AutonomousML_LockfreeCasAba",
            220,
            1,
            1.6,
            72.4,
            "LockfreeCasAbaProductionTrace_false_sharing_pad_Probe_040"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_041",
            "atomic_stamped_baseline",
            "O_1_CONST_LOCKFREECASABA",
            "StreamIngest_LockfreeCasAba",
            50,
            2,
            1.75,
            91.0,
            "LockfreeCasAbaBaseline_atomic_stamped_Probe_041"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_042",
            "memory_fence_hb_streamingload",
            "O_LOG_N_LOCKFREECASABA",
            "FinTechLedger_LockfreeCasAba",
            68,
            3,
            1.9,
            96.0,
            "LockfreeCasAbaStreamingLoad_memory_fence_hb_Probe_042"
        ));
        return batch;
    }

    private static List<LockfreeCasAbaScenarioSpec> loadPhaseThreeEntries() {
        List<LockfreeCasAbaScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_043",
            "volatile_publish_productiontrace",
            "O_N_LOG_N_LOCKFREECASABA",
            "RealTimeAds_LockfreeCasAba",
            133,
            4,
            2.05,
            89.8,
            "LockfreeCasAbaProductionTrace_volatile_publish_Probe_043"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_044",
            "varhandle_acquire_baseline",
            "O_N_SQRT_N_LOCKFREECASABA",
            "DistributedKV_LockfreeCasAba",
            175,
            5,
            2.2,
            83.9,
            "LockfreeCasAbaBaseline_varhandle_acquire_Probe_044"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_045",
            "false_sharing_pad_streamingload",
            "O_N_2_QUAD_LOCKFREECASABA",
            "CloudInfra_LockfreeCasAba",
            245,
            1,
            1.0,
            75.2,
            "LockfreeCasAbaStreamingLoad_false_sharing_pad_Probe_045"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_046",
            "atomic_stamped_scaleout",
            "O_1_CONST_LOCKFREECASABA",
            "HyperScaleDB_LockfreeCasAba",
            75,
            2,
            1.15,
            93.8,
            "LockfreeCasAbaScaleOut_atomic_stamped_Probe_046"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_047",
            "memory_fence_hb_latencybudget",
            "O_LOG_N_LOCKFREECASABA",
            "DevProductivity_LockfreeCasAba",
            93,
            3,
            1.3,
            90.8,
            "LockfreeCasAbaLatencyBudget_memory_fence_hb_Probe_047"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_048",
            "volatile_publish_memoryceiling",
            "O_N_LINEAR_LOCKFREECASABA",
            "RealTimeAds_LockfreeCasAba",
            125,
            4,
            1.45,
            86.1,
            "LockfreeCasAbaMemoryCeiling_volatile_publish_Probe_048"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_049",
            "varhandle_acquire_regressioncheck",
            "O_N_LOG_N_LOCKFREECASABA",
            "DistributedKV_LockfreeCasAba",
            163,
            5,
            1.6,
            91.2,
            "LockfreeCasAbaRegressionCheck_varhandle_acquire_Probe_049"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_050",
            "false_sharing_pad_zerodowntime",
            "O_N_SQRT_N_LOCKFREECASABA",
            "CloudInfra_LockfreeCasAba",
            205,
            1,
            1.75,
            85.3,
            "LockfreeCasAbaZeroDowntime_false_sharing_pad_Probe_050"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_051",
            "atomic_stamped_staffreview",
            "O_N_2_QUAD_LOCKFREECASABA",
            "HyperScaleDB_LockfreeCasAba",
            190,
            2,
            1.9,
            76.6,
            "LockfreeCasAbaStaffReview_atomic_stamped_Probe_051"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_052",
            "memory_fence_hb_edgeboundary",
            "O_1_CONST_LOCKFREECASABA",
            "DevProductivity_LockfreeCasAba",
            20,
            3,
            2.05,
            95.2,
            "LockfreeCasAbaEdgeBoundary_memory_fence_hb_Probe_052"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_053",
            "volatile_publish_faultrecovery",
            "O_LOG_N_LOCKFREECASABA",
            "RealTimeAds_LockfreeCasAba",
            38,
            4,
            2.2,
            92.2,
            "LockfreeCasAbaFaultRecovery_volatile_publish_Probe_053"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_054",
            "varhandle_acquire_shardrebalance",
            "O_N_LINEAR_LOCKFREECASABA",
            "DistributedKV_LockfreeCasAba",
            70,
            5,
            1.0,
            87.5,
            "LockfreeCasAbaShardRebalance_varhandle_acquire_Probe_054"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_055",
            "false_sharing_pad_lockcontention",
            "O_N_LOG_N_LOCKFREECASABA",
            "CloudInfra_LockfreeCasAba",
            108,
            1,
            1.15,
            82.8,
            "LockfreeCasAbaLockContention_false_sharing_pad_Probe_055"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_056",
            "atomic_stamped_invariantaudit",
            "O_N_SQRT_N_LOCKFREECASABA",
            "HyperScaleDB_LockfreeCasAba",
            150,
            2,
            1.3,
            86.7,
            "LockfreeCasAbaInvariantAudit_atomic_stamped_Probe_056"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_057",
            "memory_fence_hb_failoverdrill",
            "O_N_2_QUAD_LOCKFREECASABA",
            "DevProductivity_LockfreeCasAba",
            220,
            3,
            1.45,
            78.0,
            "LockfreeCasAbaFailoverDrill_memory_fence_hb_Probe_057"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_058",
            "volatile_publish_productiontrace",
            "O_1_CONST_LOCKFREECASABA",
            "RealTimeAds_LockfreeCasAba",
            50,
            4,
            1.6,
            96.0,
            "LockfreeCasAbaProductionTrace_volatile_publish_Probe_058"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_059",
            "varhandle_acquire_baseline",
            "O_LOG_N_LOCKFREECASABA",
            "DistributedKV_LockfreeCasAba",
            68,
            5,
            1.75,
            93.6,
            "LockfreeCasAbaBaseline_varhandle_acquire_Probe_059"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_060",
            "false_sharing_pad_streamingload",
            "O_N_LINEAR_LOCKFREECASABA",
            "CloudInfra_LockfreeCasAba",
            100,
            1,
            1.9,
            88.9,
            "LockfreeCasAbaStreamingLoad_false_sharing_pad_Probe_060"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_061",
            "atomic_stamped_scaleout",
            "O_N_LOG_N_LOCKFREECASABA",
            "HyperScaleDB_LockfreeCasAba",
            138,
            2,
            2.05,
            84.2,
            "LockfreeCasAbaScaleOut_atomic_stamped_Probe_061"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_062",
            "memory_fence_hb_latencybudget",
            "O_N_SQRT_N_LOCKFREECASABA",
            "DevProductivity_LockfreeCasAba",
            180,
            3,
            2.2,
            78.3,
            "LockfreeCasAbaLatencyBudget_memory_fence_hb_Probe_062"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_063",
            "volatile_publish_memoryceiling",
            "O_N_2_QUAD_LOCKFREECASABA",
            "RealTimeAds_LockfreeCasAba",
            250,
            4,
            1.0,
            79.4,
            "LockfreeCasAbaMemoryCeiling_volatile_publish_Probe_063"
        ));
        return batch;
    }

    private static List<LockfreeCasAbaScenarioSpec> loadPhaseFourEntries() {
        List<LockfreeCasAbaScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_064",
            "varhandle_acquire_scaleout",
            "O_LOG_N_LOCKFREECASABA",
            "AutonomousML_LockfreeCasAba",
            93,
            5,
            1.15,
            96.0,
            "LockfreeCasAbaScaleOut_varhandle_acquire_Probe_064"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_065",
            "false_sharing_pad_latencybudget",
            "O_N_LINEAR_LOCKFREECASABA",
            "StreamIngest_LockfreeCasAba",
            125,
            1,
            1.3,
            91.7,
            "LockfreeCasAbaLatencyBudget_false_sharing_pad_Probe_065"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_066",
            "atomic_stamped_memoryceiling",
            "O_N_LOG_N_LOCKFREECASABA",
            "FinTechLedger_LockfreeCasAba",
            163,
            2,
            1.45,
            87.0,
            "LockfreeCasAbaMemoryCeiling_atomic_stamped_Probe_066"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_067",
            "memory_fence_hb_regressioncheck",
            "O_N_SQRT_N_LOCKFREECASABA",
            "EdgeSecurity_LockfreeCasAba",
            205,
            3,
            1.6,
            81.1,
            "LockfreeCasAbaRegressionCheck_memory_fence_hb_Probe_067"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_068",
            "volatile_publish_zerodowntime",
            "O_N_2_QUAD_LOCKFREECASABA",
            "CorePlatform_LockfreeCasAba",
            190,
            4,
            1.75,
            72.4,
            "LockfreeCasAbaZeroDowntime_volatile_publish_Probe_068"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_069",
            "varhandle_acquire_staffreview",
            "O_1_CONST_LOCKFREECASABA",
            "AutonomousML_LockfreeCasAba",
            20,
            5,
            1.9,
            91.0,
            "LockfreeCasAbaStaffReview_varhandle_acquire_Probe_069"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_070",
            "false_sharing_pad_edgeboundary",
            "O_LOG_N_LOCKFREECASABA",
            "StreamIngest_LockfreeCasAba",
            38,
            1,
            2.05,
            96.0,
            "LockfreeCasAbaEdgeBoundary_false_sharing_pad_Probe_070"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_071",
            "atomic_stamped_faultrecovery",
            "O_N_LINEAR_LOCKFREECASABA",
            "FinTechLedger_LockfreeCasAba",
            70,
            2,
            2.2,
            93.1,
            "LockfreeCasAbaFaultRecovery_atomic_stamped_Probe_071"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_072",
            "memory_fence_hb_shardrebalance",
            "O_N_LOG_N_LOCKFREECASABA",
            "EdgeSecurity_LockfreeCasAba",
            108,
            3,
            1.0,
            88.4,
            "LockfreeCasAbaShardRebalance_memory_fence_hb_Probe_072"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_073",
            "volatile_publish_lockcontention",
            "O_N_SQRT_N_LOCKFREECASABA",
            "CorePlatform_LockfreeCasAba",
            150,
            4,
            1.15,
            82.5,
            "LockfreeCasAbaLockContention_volatile_publish_Probe_073"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_074",
            "varhandle_acquire_invariantaudit",
            "O_N_2_QUAD_LOCKFREECASABA",
            "AutonomousML_LockfreeCasAba",
            220,
            5,
            1.3,
            73.8,
            "LockfreeCasAbaInvariantAudit_varhandle_acquire_Probe_074"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_075",
            "false_sharing_pad_failoverdrill",
            "O_1_CONST_LOCKFREECASABA",
            "StreamIngest_LockfreeCasAba",
            50,
            1,
            1.45,
            92.4,
            "LockfreeCasAbaFailoverDrill_false_sharing_pad_Probe_075"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_076",
            "atomic_stamped_productiontrace",
            "O_LOG_N_LOCKFREECASABA",
            "FinTechLedger_LockfreeCasAba",
            68,
            2,
            1.6,
            89.4,
            "LockfreeCasAbaProductionTrace_atomic_stamped_Probe_076"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_077",
            "memory_fence_hb_baseline",
            "O_N_LINEAR_LOCKFREECASABA",
            "EdgeSecurity_LockfreeCasAba",
            100,
            3,
            1.75,
            94.5,
            "LockfreeCasAbaBaseline_memory_fence_hb_Probe_077"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_078",
            "volatile_publish_streamingload",
            "O_N_LOG_N_LOCKFREECASABA",
            "CorePlatform_LockfreeCasAba",
            138,
            4,
            1.9,
            89.8,
            "LockfreeCasAbaStreamingLoad_volatile_publish_Probe_078"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_079",
            "varhandle_acquire_scaleout",
            "O_N_SQRT_N_LOCKFREECASABA",
            "AutonomousML_LockfreeCasAba",
            180,
            5,
            2.05,
            83.9,
            "LockfreeCasAbaScaleOut_varhandle_acquire_Probe_079"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_080",
            "false_sharing_pad_latencybudget",
            "O_N_2_QUAD_LOCKFREECASABA",
            "StreamIngest_LockfreeCasAba",
            250,
            1,
            2.2,
            75.2,
            "LockfreeCasAbaLatencyBudget_false_sharing_pad_Probe_080"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_081",
            "atomic_stamped_memoryceiling",
            "O_1_CONST_LOCKFREECASABA",
            "FinTechLedger_LockfreeCasAba",
            80,
            2,
            1.0,
            93.8,
            "LockfreeCasAbaMemoryCeiling_atomic_stamped_Probe_081"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_082",
            "memory_fence_hb_regressioncheck",
            "O_LOG_N_LOCKFREECASABA",
            "EdgeSecurity_LockfreeCasAba",
            98,
            3,
            1.15,
            90.8,
            "LockfreeCasAbaRegressionCheck_memory_fence_hb_Probe_082"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_083",
            "volatile_publish_zerodowntime",
            "O_N_LINEAR_LOCKFREECASABA",
            "CorePlatform_LockfreeCasAba",
            130,
            4,
            1.3,
            86.1,
            "LockfreeCasAbaZeroDowntime_volatile_publish_Probe_083"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_084",
            "varhandle_acquire_staffreview",
            "O_N_LOG_N_LOCKFREECASABA",
            "AutonomousML_LockfreeCasAba",
            168,
            5,
            1.45,
            91.2,
            "LockfreeCasAbaStaffReview_varhandle_acquire_Probe_084"
        ));
        return batch;
    }

    private static List<LockfreeCasAbaScenarioSpec> loadPhaseFiveEntries() {
        List<LockfreeCasAbaScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_085",
            "false_sharing_pad_regressioncheck",
            "O_N_2_QUAD_LOCKFREECASABA",
            "HyperScaleDB_LockfreeCasAba",
            190,
            1,
            1.6,
            78.0,
            "LockfreeCasAbaRegressionCheck_false_sharing_pad_Probe_085"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_086",
            "atomic_stamped_zerodowntime",
            "O_1_CONST_LOCKFREECASABA",
            "DevProductivity_LockfreeCasAba",
            20,
            2,
            1.75,
            96.0,
            "LockfreeCasAbaZeroDowntime_atomic_stamped_Probe_086"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_087",
            "memory_fence_hb_staffreview",
            "O_LOG_N_LOCKFREECASABA",
            "RealTimeAds_LockfreeCasAba",
            38,
            3,
            1.9,
            93.6,
            "LockfreeCasAbaStaffReview_memory_fence_hb_Probe_087"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_088",
            "volatile_publish_edgeboundary",
            "O_N_LINEAR_LOCKFREECASABA",
            "DistributedKV_LockfreeCasAba",
            70,
            4,
            2.05,
            88.9,
            "LockfreeCasAbaEdgeBoundary_volatile_publish_Probe_088"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_089",
            "varhandle_acquire_faultrecovery",
            "O_N_LOG_N_LOCKFREECASABA",
            "CloudInfra_LockfreeCasAba",
            108,
            5,
            2.2,
            84.2,
            "LockfreeCasAbaFaultRecovery_varhandle_acquire_Probe_089"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_090",
            "false_sharing_pad_shardrebalance",
            "O_N_SQRT_N_LOCKFREECASABA",
            "HyperScaleDB_LockfreeCasAba",
            150,
            1,
            1.0,
            78.3,
            "LockfreeCasAbaShardRebalance_false_sharing_pad_Probe_090"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_091",
            "atomic_stamped_lockcontention",
            "O_N_2_QUAD_LOCKFREECASABA",
            "DevProductivity_LockfreeCasAba",
            220,
            2,
            1.15,
            79.4,
            "LockfreeCasAbaLockContention_atomic_stamped_Probe_091"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_092",
            "memory_fence_hb_invariantaudit",
            "O_1_CONST_LOCKFREECASABA",
            "RealTimeAds_LockfreeCasAba",
            50,
            3,
            1.3,
            96.0,
            "LockfreeCasAbaInvariantAudit_memory_fence_hb_Probe_092"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_093",
            "volatile_publish_failoverdrill",
            "O_LOG_N_LOCKFREECASABA",
            "DistributedKV_LockfreeCasAba",
            68,
            4,
            1.45,
            95.0,
            "LockfreeCasAbaFailoverDrill_volatile_publish_Probe_093"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_094",
            "varhandle_acquire_productiontrace",
            "O_N_LINEAR_LOCKFREECASABA",
            "CloudInfra_LockfreeCasAba",
            100,
            5,
            1.6,
            90.3,
            "LockfreeCasAbaProductionTrace_varhandle_acquire_Probe_094"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_095",
            "false_sharing_pad_baseline",
            "O_N_LOG_N_LOCKFREECASABA",
            "HyperScaleDB_LockfreeCasAba",
            138,
            1,
            1.75,
            85.6,
            "LockfreeCasAbaBaseline_false_sharing_pad_Probe_095"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_096",
            "atomic_stamped_streamingload",
            "O_N_SQRT_N_LOCKFREECASABA",
            "DevProductivity_LockfreeCasAba",
            180,
            2,
            1.9,
            79.7,
            "LockfreeCasAbaStreamingLoad_atomic_stamped_Probe_096"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_097",
            "memory_fence_hb_scaleout",
            "O_N_2_QUAD_LOCKFREECASABA",
            "RealTimeAds_LockfreeCasAba",
            250,
            3,
            2.05,
            71.0,
            "LockfreeCasAbaScaleOut_memory_fence_hb_Probe_097"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_098",
            "volatile_publish_latencybudget",
            "O_1_CONST_LOCKFREECASABA",
            "DistributedKV_LockfreeCasAba",
            80,
            4,
            2.2,
            96.0,
            "LockfreeCasAbaLatencyBudget_volatile_publish_Probe_098"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_099",
            "varhandle_acquire_memoryceiling",
            "O_LOG_N_LOCKFREECASABA",
            "CloudInfra_LockfreeCasAba",
            98,
            5,
            1.0,
            96.0,
            "LockfreeCasAbaMemoryCeiling_varhandle_acquire_Probe_099"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_100",
            "false_sharing_pad_regressioncheck",
            "O_N_LINEAR_LOCKFREECASABA",
            "HyperScaleDB_LockfreeCasAba",
            130,
            1,
            1.15,
            91.7,
            "LockfreeCasAbaRegressionCheck_false_sharing_pad_Probe_100"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_atomic_stamped_101",
            "atomic_stamped_zerodowntime",
            "O_N_LOG_N_LOCKFREECASABA",
            "DevProductivity_LockfreeCasAba",
            168,
            2,
            1.3,
            87.0,
            "LockfreeCasAbaZeroDowntime_atomic_stamped_Probe_101"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_memory_fence_hb_102",
            "memory_fence_hb_staffreview",
            "O_N_SQRT_N_LOCKFREECASABA",
            "RealTimeAds_LockfreeCasAba",
            125,
            3,
            1.45,
            81.1,
            "LockfreeCasAbaStaffReview_memory_fence_hb_Probe_102"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_volatile_publish_103",
            "volatile_publish_edgeboundary",
            "O_N_2_QUAD_LOCKFREECASABA",
            "DistributedKV_LockfreeCasAba",
            195,
            4,
            1.6,
            72.4,
            "LockfreeCasAbaEdgeBoundary_volatile_publish_Probe_103"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_varhandle_acquire_104",
            "varhandle_acquire_faultrecovery",
            "O_1_CONST_LOCKFREECASABA",
            "CloudInfra_LockfreeCasAba",
            25,
            5,
            1.75,
            91.0,
            "LockfreeCasAbaFaultRecovery_varhandle_acquire_Probe_104"
        ));
        batch.add(new LockfreeCasAbaScenarioSpec(
            "lockfree_cas_aba_false_sharing_pad_105",
            "false_sharing_pad_shardrebalance",
            "O_LOG_N_LOCKFREECASABA",
            "HyperScaleDB_LockfreeCasAba",
            43,
            1,
            1.9,
            96.0,
            "LockfreeCasAbaShardRebalance_false_sharing_pad_Probe_105"
        ));
        return batch;
    }

    public double computeLockfreeCasAbaAtomicStampedMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for LockfreeCasAba.atomic_stamped");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeLockfreeCasAbaMemoryFenceHbMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for LockfreeCasAba.memory_fence_hb");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeLockfreeCasAbaVolatilePublishMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for LockfreeCasAba.volatile_publish");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeLockfreeCasAbaVarhandleAcquireMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for LockfreeCasAba.varhandle_acquire");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeLockfreeCasAbaFalseSharingPadMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for LockfreeCasAba.false_sharing_pad");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
