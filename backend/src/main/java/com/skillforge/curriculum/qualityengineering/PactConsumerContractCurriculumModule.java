package com.skillforge.curriculum.qualityengineering;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class PactConsumerContractCurriculumModule {

    public record PactConsumerContractScenarioSpec(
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

    public record PactConsumerContractEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<PactConsumerContractScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, PactConsumerContractScenarioSpec> registryIndex = new LinkedHashMap<>();

    public PactConsumerContractCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<PactConsumerContractScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public PactConsumerContractEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<PactConsumerContractScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new PactConsumerContractEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<PactConsumerContractScenarioSpec> loadPhaseOneEntries() {
        List<PactConsumerContractScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_001",
            "schema_evol_compat_edgeboundary",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "CloudInfra_PactConsumerContract",
            33,
            2,
            1.15,
            96.0,
            "PactConsumerContractEdgeBoundary_schema_evol_compat_Probe_001"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_002",
            "provider_state_seed_faultrecovery",
            "O_N_LINEAR_PACTCONSUMERCONTRACT",
            "HyperScaleDB_PactConsumerContract",
            65,
            3,
            1.3,
            91.7,
            "PactConsumerContractFaultRecovery_provider_state_seed_Probe_002"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_003",
            "can_i_deploy_matrix_shardrebalance",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "DevProductivity_PactConsumerContract",
            103,
            4,
            1.45,
            87.0,
            "PactConsumerContractShardRebalance_can_i_deploy_matrix_Probe_003"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_004",
            "breaking_field_diff_lockcontention",
            "O_N_SQRT_N_PACTCONSUMERCONTRACT",
            "RealTimeAds_PactConsumerContract",
            145,
            5,
            1.6,
            81.1,
            "PactConsumerContractLockContention_breaking_field_diff_Probe_004"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_005",
            "webhook_verify_invariantaudit",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "DistributedKV_PactConsumerContract",
            215,
            1,
            1.75,
            72.4,
            "PactConsumerContractInvariantAudit_webhook_verify_Probe_005"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_006",
            "schema_evol_compat_failoverdrill",
            "O_1_CONST_PACTCONSUMERCONTRACT",
            "CloudInfra_PactConsumerContract",
            45,
            2,
            1.9,
            91.0,
            "PactConsumerContractFailoverDrill_schema_evol_compat_Probe_006"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_007",
            "provider_state_seed_productiontrace",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "HyperScaleDB_PactConsumerContract",
            63,
            3,
            2.05,
            96.0,
            "PactConsumerContractProductionTrace_provider_state_seed_Probe_007"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_008",
            "can_i_deploy_matrix_baseline",
            "O_N_LINEAR_PACTCONSUMERCONTRACT",
            "DevProductivity_PactConsumerContract",
            95,
            4,
            2.2,
            93.1,
            "PactConsumerContractBaseline_can_i_deploy_matrix_Probe_008"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_009",
            "breaking_field_diff_streamingload",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "RealTimeAds_PactConsumerContract",
            133,
            5,
            1.0,
            88.4,
            "PactConsumerContractStreamingLoad_breaking_field_diff_Probe_009"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_010",
            "webhook_verify_scaleout",
            "O_N_SQRT_N_PACTCONSUMERCONTRACT",
            "DistributedKV_PactConsumerContract",
            175,
            1,
            1.15,
            82.5,
            "PactConsumerContractScaleOut_webhook_verify_Probe_010"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_011",
            "schema_evol_compat_latencybudget",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "CloudInfra_PactConsumerContract",
            245,
            2,
            1.3,
            73.8,
            "PactConsumerContractLatencyBudget_schema_evol_compat_Probe_011"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_012",
            "provider_state_seed_memoryceiling",
            "O_1_CONST_PACTCONSUMERCONTRACT",
            "HyperScaleDB_PactConsumerContract",
            75,
            3,
            1.45,
            92.4,
            "PactConsumerContractMemoryCeiling_provider_state_seed_Probe_012"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_013",
            "can_i_deploy_matrix_regressioncheck",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "DevProductivity_PactConsumerContract",
            93,
            4,
            1.6,
            89.4,
            "PactConsumerContractRegressionCheck_can_i_deploy_matrix_Probe_013"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_014",
            "breaking_field_diff_zerodowntime",
            "O_N_LINEAR_PACTCONSUMERCONTRACT",
            "RealTimeAds_PactConsumerContract",
            125,
            5,
            1.75,
            94.5,
            "PactConsumerContractZeroDowntime_breaking_field_diff_Probe_014"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_015",
            "webhook_verify_staffreview",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "DistributedKV_PactConsumerContract",
            163,
            1,
            1.9,
            89.8,
            "PactConsumerContractStaffReview_webhook_verify_Probe_015"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_016",
            "schema_evol_compat_edgeboundary",
            "O_N_SQRT_N_PACTCONSUMERCONTRACT",
            "CloudInfra_PactConsumerContract",
            205,
            2,
            2.05,
            83.9,
            "PactConsumerContractEdgeBoundary_schema_evol_compat_Probe_016"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_017",
            "provider_state_seed_faultrecovery",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "HyperScaleDB_PactConsumerContract",
            190,
            3,
            2.2,
            75.2,
            "PactConsumerContractFaultRecovery_provider_state_seed_Probe_017"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_018",
            "can_i_deploy_matrix_shardrebalance",
            "O_1_CONST_PACTCONSUMERCONTRACT",
            "DevProductivity_PactConsumerContract",
            20,
            4,
            1.0,
            93.8,
            "PactConsumerContractShardRebalance_can_i_deploy_matrix_Probe_018"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_019",
            "breaking_field_diff_lockcontention",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "RealTimeAds_PactConsumerContract",
            38,
            5,
            1.15,
            90.8,
            "PactConsumerContractLockContention_breaking_field_diff_Probe_019"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_020",
            "webhook_verify_invariantaudit",
            "O_N_LINEAR_PACTCONSUMERCONTRACT",
            "DistributedKV_PactConsumerContract",
            70,
            1,
            1.3,
            86.1,
            "PactConsumerContractInvariantAudit_webhook_verify_Probe_020"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_021",
            "schema_evol_compat_failoverdrill",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "CloudInfra_PactConsumerContract",
            108,
            2,
            1.45,
            91.2,
            "PactConsumerContractFailoverDrill_schema_evol_compat_Probe_021"
        ));
        return batch;
    }

    private static List<PactConsumerContractScenarioSpec> loadPhaseTwoEntries() {
        List<PactConsumerContractScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_022",
            "provider_state_seed_lockcontention",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "FinTechLedger_PactConsumerContract",
            215,
            3,
            1.6,
            78.0,
            "PactConsumerContractLockContention_provider_state_seed_Probe_022"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_023",
            "can_i_deploy_matrix_invariantaudit",
            "O_1_CONST_PACTCONSUMERCONTRACT",
            "EdgeSecurity_PactConsumerContract",
            45,
            4,
            1.75,
            96.0,
            "PactConsumerContractInvariantAudit_can_i_deploy_matrix_Probe_023"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_024",
            "breaking_field_diff_failoverdrill",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "CorePlatform_PactConsumerContract",
            63,
            5,
            1.9,
            93.6,
            "PactConsumerContractFailoverDrill_breaking_field_diff_Probe_024"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_025",
            "webhook_verify_productiontrace",
            "O_N_LINEAR_PACTCONSUMERCONTRACT",
            "AutonomousML_PactConsumerContract",
            95,
            1,
            2.05,
            88.9,
            "PactConsumerContractProductionTrace_webhook_verify_Probe_025"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_026",
            "schema_evol_compat_baseline",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "StreamIngest_PactConsumerContract",
            133,
            2,
            2.2,
            84.2,
            "PactConsumerContractBaseline_schema_evol_compat_Probe_026"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_027",
            "provider_state_seed_streamingload",
            "O_N_SQRT_N_PACTCONSUMERCONTRACT",
            "FinTechLedger_PactConsumerContract",
            175,
            3,
            1.0,
            78.3,
            "PactConsumerContractStreamingLoad_provider_state_seed_Probe_027"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_028",
            "can_i_deploy_matrix_scaleout",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "EdgeSecurity_PactConsumerContract",
            245,
            4,
            1.15,
            79.4,
            "PactConsumerContractScaleOut_can_i_deploy_matrix_Probe_028"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_029",
            "breaking_field_diff_latencybudget",
            "O_1_CONST_PACTCONSUMERCONTRACT",
            "CorePlatform_PactConsumerContract",
            75,
            5,
            1.3,
            96.0,
            "PactConsumerContractLatencyBudget_breaking_field_diff_Probe_029"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_030",
            "webhook_verify_memoryceiling",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "AutonomousML_PactConsumerContract",
            93,
            1,
            1.45,
            95.0,
            "PactConsumerContractMemoryCeiling_webhook_verify_Probe_030"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_031",
            "schema_evol_compat_regressioncheck",
            "O_N_LINEAR_PACTCONSUMERCONTRACT",
            "StreamIngest_PactConsumerContract",
            125,
            2,
            1.6,
            90.3,
            "PactConsumerContractRegressionCheck_schema_evol_compat_Probe_031"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_032",
            "provider_state_seed_zerodowntime",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "FinTechLedger_PactConsumerContract",
            163,
            3,
            1.75,
            85.6,
            "PactConsumerContractZeroDowntime_provider_state_seed_Probe_032"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_033",
            "can_i_deploy_matrix_staffreview",
            "O_N_SQRT_N_PACTCONSUMERCONTRACT",
            "EdgeSecurity_PactConsumerContract",
            205,
            4,
            1.9,
            79.7,
            "PactConsumerContractStaffReview_can_i_deploy_matrix_Probe_033"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_034",
            "breaking_field_diff_edgeboundary",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "CorePlatform_PactConsumerContract",
            190,
            5,
            2.05,
            71.0,
            "PactConsumerContractEdgeBoundary_breaking_field_diff_Probe_034"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_035",
            "webhook_verify_faultrecovery",
            "O_1_CONST_PACTCONSUMERCONTRACT",
            "AutonomousML_PactConsumerContract",
            20,
            1,
            2.2,
            96.0,
            "PactConsumerContractFaultRecovery_webhook_verify_Probe_035"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_036",
            "schema_evol_compat_shardrebalance",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "StreamIngest_PactConsumerContract",
            38,
            2,
            1.0,
            96.0,
            "PactConsumerContractShardRebalance_schema_evol_compat_Probe_036"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_037",
            "provider_state_seed_lockcontention",
            "O_N_LINEAR_PACTCONSUMERCONTRACT",
            "FinTechLedger_PactConsumerContract",
            70,
            3,
            1.15,
            91.7,
            "PactConsumerContractLockContention_provider_state_seed_Probe_037"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_038",
            "can_i_deploy_matrix_invariantaudit",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "EdgeSecurity_PactConsumerContract",
            108,
            4,
            1.3,
            87.0,
            "PactConsumerContractInvariantAudit_can_i_deploy_matrix_Probe_038"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_039",
            "breaking_field_diff_failoverdrill",
            "O_N_SQRT_N_PACTCONSUMERCONTRACT",
            "CorePlatform_PactConsumerContract",
            150,
            5,
            1.45,
            81.1,
            "PactConsumerContractFailoverDrill_breaking_field_diff_Probe_039"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_040",
            "webhook_verify_productiontrace",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "AutonomousML_PactConsumerContract",
            220,
            1,
            1.6,
            72.4,
            "PactConsumerContractProductionTrace_webhook_verify_Probe_040"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_041",
            "schema_evol_compat_baseline",
            "O_1_CONST_PACTCONSUMERCONTRACT",
            "StreamIngest_PactConsumerContract",
            50,
            2,
            1.75,
            91.0,
            "PactConsumerContractBaseline_schema_evol_compat_Probe_041"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_042",
            "provider_state_seed_streamingload",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "FinTechLedger_PactConsumerContract",
            68,
            3,
            1.9,
            96.0,
            "PactConsumerContractStreamingLoad_provider_state_seed_Probe_042"
        ));
        return batch;
    }

    private static List<PactConsumerContractScenarioSpec> loadPhaseThreeEntries() {
        List<PactConsumerContractScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_043",
            "can_i_deploy_matrix_productiontrace",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "RealTimeAds_PactConsumerContract",
            133,
            4,
            2.05,
            89.8,
            "PactConsumerContractProductionTrace_can_i_deploy_matrix_Probe_043"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_044",
            "breaking_field_diff_baseline",
            "O_N_SQRT_N_PACTCONSUMERCONTRACT",
            "DistributedKV_PactConsumerContract",
            175,
            5,
            2.2,
            83.9,
            "PactConsumerContractBaseline_breaking_field_diff_Probe_044"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_045",
            "webhook_verify_streamingload",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "CloudInfra_PactConsumerContract",
            245,
            1,
            1.0,
            75.2,
            "PactConsumerContractStreamingLoad_webhook_verify_Probe_045"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_046",
            "schema_evol_compat_scaleout",
            "O_1_CONST_PACTCONSUMERCONTRACT",
            "HyperScaleDB_PactConsumerContract",
            75,
            2,
            1.15,
            93.8,
            "PactConsumerContractScaleOut_schema_evol_compat_Probe_046"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_047",
            "provider_state_seed_latencybudget",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "DevProductivity_PactConsumerContract",
            93,
            3,
            1.3,
            90.8,
            "PactConsumerContractLatencyBudget_provider_state_seed_Probe_047"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_048",
            "can_i_deploy_matrix_memoryceiling",
            "O_N_LINEAR_PACTCONSUMERCONTRACT",
            "RealTimeAds_PactConsumerContract",
            125,
            4,
            1.45,
            86.1,
            "PactConsumerContractMemoryCeiling_can_i_deploy_matrix_Probe_048"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_049",
            "breaking_field_diff_regressioncheck",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "DistributedKV_PactConsumerContract",
            163,
            5,
            1.6,
            91.2,
            "PactConsumerContractRegressionCheck_breaking_field_diff_Probe_049"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_050",
            "webhook_verify_zerodowntime",
            "O_N_SQRT_N_PACTCONSUMERCONTRACT",
            "CloudInfra_PactConsumerContract",
            205,
            1,
            1.75,
            85.3,
            "PactConsumerContractZeroDowntime_webhook_verify_Probe_050"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_051",
            "schema_evol_compat_staffreview",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "HyperScaleDB_PactConsumerContract",
            190,
            2,
            1.9,
            76.6,
            "PactConsumerContractStaffReview_schema_evol_compat_Probe_051"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_052",
            "provider_state_seed_edgeboundary",
            "O_1_CONST_PACTCONSUMERCONTRACT",
            "DevProductivity_PactConsumerContract",
            20,
            3,
            2.05,
            95.2,
            "PactConsumerContractEdgeBoundary_provider_state_seed_Probe_052"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_053",
            "can_i_deploy_matrix_faultrecovery",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "RealTimeAds_PactConsumerContract",
            38,
            4,
            2.2,
            92.2,
            "PactConsumerContractFaultRecovery_can_i_deploy_matrix_Probe_053"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_054",
            "breaking_field_diff_shardrebalance",
            "O_N_LINEAR_PACTCONSUMERCONTRACT",
            "DistributedKV_PactConsumerContract",
            70,
            5,
            1.0,
            87.5,
            "PactConsumerContractShardRebalance_breaking_field_diff_Probe_054"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_055",
            "webhook_verify_lockcontention",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "CloudInfra_PactConsumerContract",
            108,
            1,
            1.15,
            82.8,
            "PactConsumerContractLockContention_webhook_verify_Probe_055"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_056",
            "schema_evol_compat_invariantaudit",
            "O_N_SQRT_N_PACTCONSUMERCONTRACT",
            "HyperScaleDB_PactConsumerContract",
            150,
            2,
            1.3,
            86.7,
            "PactConsumerContractInvariantAudit_schema_evol_compat_Probe_056"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_057",
            "provider_state_seed_failoverdrill",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "DevProductivity_PactConsumerContract",
            220,
            3,
            1.45,
            78.0,
            "PactConsumerContractFailoverDrill_provider_state_seed_Probe_057"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_058",
            "can_i_deploy_matrix_productiontrace",
            "O_1_CONST_PACTCONSUMERCONTRACT",
            "RealTimeAds_PactConsumerContract",
            50,
            4,
            1.6,
            96.0,
            "PactConsumerContractProductionTrace_can_i_deploy_matrix_Probe_058"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_059",
            "breaking_field_diff_baseline",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "DistributedKV_PactConsumerContract",
            68,
            5,
            1.75,
            93.6,
            "PactConsumerContractBaseline_breaking_field_diff_Probe_059"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_060",
            "webhook_verify_streamingload",
            "O_N_LINEAR_PACTCONSUMERCONTRACT",
            "CloudInfra_PactConsumerContract",
            100,
            1,
            1.9,
            88.9,
            "PactConsumerContractStreamingLoad_webhook_verify_Probe_060"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_061",
            "schema_evol_compat_scaleout",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "HyperScaleDB_PactConsumerContract",
            138,
            2,
            2.05,
            84.2,
            "PactConsumerContractScaleOut_schema_evol_compat_Probe_061"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_062",
            "provider_state_seed_latencybudget",
            "O_N_SQRT_N_PACTCONSUMERCONTRACT",
            "DevProductivity_PactConsumerContract",
            180,
            3,
            2.2,
            78.3,
            "PactConsumerContractLatencyBudget_provider_state_seed_Probe_062"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_063",
            "can_i_deploy_matrix_memoryceiling",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "RealTimeAds_PactConsumerContract",
            250,
            4,
            1.0,
            79.4,
            "PactConsumerContractMemoryCeiling_can_i_deploy_matrix_Probe_063"
        ));
        return batch;
    }

    private static List<PactConsumerContractScenarioSpec> loadPhaseFourEntries() {
        List<PactConsumerContractScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_064",
            "breaking_field_diff_scaleout",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "AutonomousML_PactConsumerContract",
            93,
            5,
            1.15,
            96.0,
            "PactConsumerContractScaleOut_breaking_field_diff_Probe_064"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_065",
            "webhook_verify_latencybudget",
            "O_N_LINEAR_PACTCONSUMERCONTRACT",
            "StreamIngest_PactConsumerContract",
            125,
            1,
            1.3,
            91.7,
            "PactConsumerContractLatencyBudget_webhook_verify_Probe_065"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_066",
            "schema_evol_compat_memoryceiling",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "FinTechLedger_PactConsumerContract",
            163,
            2,
            1.45,
            87.0,
            "PactConsumerContractMemoryCeiling_schema_evol_compat_Probe_066"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_067",
            "provider_state_seed_regressioncheck",
            "O_N_SQRT_N_PACTCONSUMERCONTRACT",
            "EdgeSecurity_PactConsumerContract",
            205,
            3,
            1.6,
            81.1,
            "PactConsumerContractRegressionCheck_provider_state_seed_Probe_067"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_068",
            "can_i_deploy_matrix_zerodowntime",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "CorePlatform_PactConsumerContract",
            190,
            4,
            1.75,
            72.4,
            "PactConsumerContractZeroDowntime_can_i_deploy_matrix_Probe_068"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_069",
            "breaking_field_diff_staffreview",
            "O_1_CONST_PACTCONSUMERCONTRACT",
            "AutonomousML_PactConsumerContract",
            20,
            5,
            1.9,
            91.0,
            "PactConsumerContractStaffReview_breaking_field_diff_Probe_069"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_070",
            "webhook_verify_edgeboundary",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "StreamIngest_PactConsumerContract",
            38,
            1,
            2.05,
            96.0,
            "PactConsumerContractEdgeBoundary_webhook_verify_Probe_070"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_071",
            "schema_evol_compat_faultrecovery",
            "O_N_LINEAR_PACTCONSUMERCONTRACT",
            "FinTechLedger_PactConsumerContract",
            70,
            2,
            2.2,
            93.1,
            "PactConsumerContractFaultRecovery_schema_evol_compat_Probe_071"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_072",
            "provider_state_seed_shardrebalance",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "EdgeSecurity_PactConsumerContract",
            108,
            3,
            1.0,
            88.4,
            "PactConsumerContractShardRebalance_provider_state_seed_Probe_072"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_073",
            "can_i_deploy_matrix_lockcontention",
            "O_N_SQRT_N_PACTCONSUMERCONTRACT",
            "CorePlatform_PactConsumerContract",
            150,
            4,
            1.15,
            82.5,
            "PactConsumerContractLockContention_can_i_deploy_matrix_Probe_073"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_074",
            "breaking_field_diff_invariantaudit",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "AutonomousML_PactConsumerContract",
            220,
            5,
            1.3,
            73.8,
            "PactConsumerContractInvariantAudit_breaking_field_diff_Probe_074"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_075",
            "webhook_verify_failoverdrill",
            "O_1_CONST_PACTCONSUMERCONTRACT",
            "StreamIngest_PactConsumerContract",
            50,
            1,
            1.45,
            92.4,
            "PactConsumerContractFailoverDrill_webhook_verify_Probe_075"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_076",
            "schema_evol_compat_productiontrace",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "FinTechLedger_PactConsumerContract",
            68,
            2,
            1.6,
            89.4,
            "PactConsumerContractProductionTrace_schema_evol_compat_Probe_076"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_077",
            "provider_state_seed_baseline",
            "O_N_LINEAR_PACTCONSUMERCONTRACT",
            "EdgeSecurity_PactConsumerContract",
            100,
            3,
            1.75,
            94.5,
            "PactConsumerContractBaseline_provider_state_seed_Probe_077"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_078",
            "can_i_deploy_matrix_streamingload",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "CorePlatform_PactConsumerContract",
            138,
            4,
            1.9,
            89.8,
            "PactConsumerContractStreamingLoad_can_i_deploy_matrix_Probe_078"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_079",
            "breaking_field_diff_scaleout",
            "O_N_SQRT_N_PACTCONSUMERCONTRACT",
            "AutonomousML_PactConsumerContract",
            180,
            5,
            2.05,
            83.9,
            "PactConsumerContractScaleOut_breaking_field_diff_Probe_079"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_080",
            "webhook_verify_latencybudget",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "StreamIngest_PactConsumerContract",
            250,
            1,
            2.2,
            75.2,
            "PactConsumerContractLatencyBudget_webhook_verify_Probe_080"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_081",
            "schema_evol_compat_memoryceiling",
            "O_1_CONST_PACTCONSUMERCONTRACT",
            "FinTechLedger_PactConsumerContract",
            80,
            2,
            1.0,
            93.8,
            "PactConsumerContractMemoryCeiling_schema_evol_compat_Probe_081"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_082",
            "provider_state_seed_regressioncheck",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "EdgeSecurity_PactConsumerContract",
            98,
            3,
            1.15,
            90.8,
            "PactConsumerContractRegressionCheck_provider_state_seed_Probe_082"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_083",
            "can_i_deploy_matrix_zerodowntime",
            "O_N_LINEAR_PACTCONSUMERCONTRACT",
            "CorePlatform_PactConsumerContract",
            130,
            4,
            1.3,
            86.1,
            "PactConsumerContractZeroDowntime_can_i_deploy_matrix_Probe_083"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_084",
            "breaking_field_diff_staffreview",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "AutonomousML_PactConsumerContract",
            168,
            5,
            1.45,
            91.2,
            "PactConsumerContractStaffReview_breaking_field_diff_Probe_084"
        ));
        return batch;
    }

    private static List<PactConsumerContractScenarioSpec> loadPhaseFiveEntries() {
        List<PactConsumerContractScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_085",
            "webhook_verify_regressioncheck",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "HyperScaleDB_PactConsumerContract",
            190,
            1,
            1.6,
            78.0,
            "PactConsumerContractRegressionCheck_webhook_verify_Probe_085"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_086",
            "schema_evol_compat_zerodowntime",
            "O_1_CONST_PACTCONSUMERCONTRACT",
            "DevProductivity_PactConsumerContract",
            20,
            2,
            1.75,
            96.0,
            "PactConsumerContractZeroDowntime_schema_evol_compat_Probe_086"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_087",
            "provider_state_seed_staffreview",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "RealTimeAds_PactConsumerContract",
            38,
            3,
            1.9,
            93.6,
            "PactConsumerContractStaffReview_provider_state_seed_Probe_087"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_088",
            "can_i_deploy_matrix_edgeboundary",
            "O_N_LINEAR_PACTCONSUMERCONTRACT",
            "DistributedKV_PactConsumerContract",
            70,
            4,
            2.05,
            88.9,
            "PactConsumerContractEdgeBoundary_can_i_deploy_matrix_Probe_088"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_089",
            "breaking_field_diff_faultrecovery",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "CloudInfra_PactConsumerContract",
            108,
            5,
            2.2,
            84.2,
            "PactConsumerContractFaultRecovery_breaking_field_diff_Probe_089"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_090",
            "webhook_verify_shardrebalance",
            "O_N_SQRT_N_PACTCONSUMERCONTRACT",
            "HyperScaleDB_PactConsumerContract",
            150,
            1,
            1.0,
            78.3,
            "PactConsumerContractShardRebalance_webhook_verify_Probe_090"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_091",
            "schema_evol_compat_lockcontention",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "DevProductivity_PactConsumerContract",
            220,
            2,
            1.15,
            79.4,
            "PactConsumerContractLockContention_schema_evol_compat_Probe_091"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_092",
            "provider_state_seed_invariantaudit",
            "O_1_CONST_PACTCONSUMERCONTRACT",
            "RealTimeAds_PactConsumerContract",
            50,
            3,
            1.3,
            96.0,
            "PactConsumerContractInvariantAudit_provider_state_seed_Probe_092"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_093",
            "can_i_deploy_matrix_failoverdrill",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "DistributedKV_PactConsumerContract",
            68,
            4,
            1.45,
            95.0,
            "PactConsumerContractFailoverDrill_can_i_deploy_matrix_Probe_093"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_094",
            "breaking_field_diff_productiontrace",
            "O_N_LINEAR_PACTCONSUMERCONTRACT",
            "CloudInfra_PactConsumerContract",
            100,
            5,
            1.6,
            90.3,
            "PactConsumerContractProductionTrace_breaking_field_diff_Probe_094"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_095",
            "webhook_verify_baseline",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "HyperScaleDB_PactConsumerContract",
            138,
            1,
            1.75,
            85.6,
            "PactConsumerContractBaseline_webhook_verify_Probe_095"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_096",
            "schema_evol_compat_streamingload",
            "O_N_SQRT_N_PACTCONSUMERCONTRACT",
            "DevProductivity_PactConsumerContract",
            180,
            2,
            1.9,
            79.7,
            "PactConsumerContractStreamingLoad_schema_evol_compat_Probe_096"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_097",
            "provider_state_seed_scaleout",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "RealTimeAds_PactConsumerContract",
            250,
            3,
            2.05,
            71.0,
            "PactConsumerContractScaleOut_provider_state_seed_Probe_097"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_098",
            "can_i_deploy_matrix_latencybudget",
            "O_1_CONST_PACTCONSUMERCONTRACT",
            "DistributedKV_PactConsumerContract",
            80,
            4,
            2.2,
            96.0,
            "PactConsumerContractLatencyBudget_can_i_deploy_matrix_Probe_098"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_099",
            "breaking_field_diff_memoryceiling",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "CloudInfra_PactConsumerContract",
            98,
            5,
            1.0,
            96.0,
            "PactConsumerContractMemoryCeiling_breaking_field_diff_Probe_099"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_100",
            "webhook_verify_regressioncheck",
            "O_N_LINEAR_PACTCONSUMERCONTRACT",
            "HyperScaleDB_PactConsumerContract",
            130,
            1,
            1.15,
            91.7,
            "PactConsumerContractRegressionCheck_webhook_verify_Probe_100"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_schema_evol_compat_101",
            "schema_evol_compat_zerodowntime",
            "O_N_LOG_N_PACTCONSUMERCONTRACT",
            "DevProductivity_PactConsumerContract",
            168,
            2,
            1.3,
            87.0,
            "PactConsumerContractZeroDowntime_schema_evol_compat_Probe_101"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_provider_state_seed_102",
            "provider_state_seed_staffreview",
            "O_N_SQRT_N_PACTCONSUMERCONTRACT",
            "RealTimeAds_PactConsumerContract",
            125,
            3,
            1.45,
            81.1,
            "PactConsumerContractStaffReview_provider_state_seed_Probe_102"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_can_i_deploy_matrix_103",
            "can_i_deploy_matrix_edgeboundary",
            "O_N_2_QUAD_PACTCONSUMERCONTRACT",
            "DistributedKV_PactConsumerContract",
            195,
            4,
            1.6,
            72.4,
            "PactConsumerContractEdgeBoundary_can_i_deploy_matrix_Probe_103"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_breaking_field_diff_104",
            "breaking_field_diff_faultrecovery",
            "O_1_CONST_PACTCONSUMERCONTRACT",
            "CloudInfra_PactConsumerContract",
            25,
            5,
            1.75,
            91.0,
            "PactConsumerContractFaultRecovery_breaking_field_diff_Probe_104"
        ));
        batch.add(new PactConsumerContractScenarioSpec(
            "pact_consumer_contract_webhook_verify_105",
            "webhook_verify_shardrebalance",
            "O_LOG_N_PACTCONSUMERCONTRACT",
            "HyperScaleDB_PactConsumerContract",
            43,
            1,
            1.9,
            96.0,
            "PactConsumerContractShardRebalance_webhook_verify_Probe_105"
        ));
        return batch;
    }

    public double computePactConsumerContractSchemaEvolCompatMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for PactConsumerContract.schema_evol_compat");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computePactConsumerContractProviderStateSeedMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for PactConsumerContract.provider_state_seed");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computePactConsumerContractCanIDeployMatrixMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for PactConsumerContract.can_i_deploy_matrix");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computePactConsumerContractBreakingFieldDiffMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for PactConsumerContract.breaking_field_diff");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computePactConsumerContractWebhookVerifyMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for PactConsumerContract.webhook_verify");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
