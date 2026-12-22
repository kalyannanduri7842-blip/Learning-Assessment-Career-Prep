package com.skillforge.curriculum.appsec;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class SupplychainSbomScanCurriculumModule {

    public record SupplychainSbomScanScenarioSpec(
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

    public record SupplychainSbomScanEvaluationSummary(
        int evaluatedCount,
        double weightedScore,
        boolean readinessCleared,
        List<SupplychainSbomScanScenarioSpec> flaggedGaps
    ) {}

    private final Map<String, SupplychainSbomScanScenarioSpec> registryIndex = new LinkedHashMap<>();

    public SupplychainSbomScanCurriculumModule() {
        for (var item : loadPhaseOneEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseTwoEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseThreeEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFourEntries()) { registryIndex.put(item.scenarioKey(), item); }
        for (var item : loadPhaseFiveEntries()) { registryIndex.put(item.scenarioKey(), item); }
    }

    public List<SupplychainSbomScanScenarioSpec> listAllScenarios() {
        return Collections.unmodifiableList(new ArrayList<>(registryIndex.values()));
    }

    public SupplychainSbomScanEvaluationSummary evaluateCandidateScores(Map<String, Double> observedScores) {
        double numerator = 0.0;
        double denominator = 0.0;
        List<SupplychainSbomScanScenarioSpec> gaps = new ArrayList<>();
        for (var entry : registryIndex.values()) {
            double score = observedScores.getOrDefault(entry.scenarioKey(), 0.0);
            numerator += score * entry.masteryWeight();
            denominator += entry.masteryWeight();
            if (score < entry.passFloorScore()) {
                gaps.add(entry);
            }
        }
        double weighted = denominator <= 0.0 ? 0.0 : Math.round((numerator / denominator) * 100.0) / 100.0;
        return new SupplychainSbomScanEvaluationSummary(registryIndex.size(), weighted, gaps.isEmpty() && weighted >= 78.0, gaps);
    }

    private static List<SupplychainSbomScanScenarioSpec> loadPhaseOneEntries() {
        List<SupplychainSbomScanScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_001",
            "cyclonedx_cve_gate_edgeboundary",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "CloudInfra_SupplychainSbomScan",
            33,
            2,
            1.15,
            96.0,
            "SupplychainSbomScanEdgeBoundary_cyclonedx_cve_gate_Probe_001"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_002",
            "slsa_provenance_faultrecovery",
            "O_N_LINEAR_SUPPLYCHAINSBOMSCAN",
            "HyperScaleDB_SupplychainSbomScan",
            65,
            3,
            1.3,
            91.7,
            "SupplychainSbomScanFaultRecovery_slsa_provenance_Probe_002"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_003",
            "sigstore_cosign_shardrebalance",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "DevProductivity_SupplychainSbomScan",
            103,
            4,
            1.45,
            87.0,
            "SupplychainSbomScanShardRebalance_sigstore_cosign_Probe_003"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_004",
            "secrets_entropy_hook_lockcontention",
            "O_N_SQRT_N_SUPPLYCHAINSBOMSCAN",
            "RealTimeAds_SupplychainSbomScan",
            145,
            5,
            1.6,
            81.1,
            "SupplychainSbomScanLockContention_secrets_entropy_hook_Probe_004"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_005",
            "dependency_pin_invariantaudit",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "DistributedKV_SupplychainSbomScan",
            215,
            1,
            1.75,
            72.4,
            "SupplychainSbomScanInvariantAudit_dependency_pin_Probe_005"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_006",
            "cyclonedx_cve_gate_failoverdrill",
            "O_1_CONST_SUPPLYCHAINSBOMSCAN",
            "CloudInfra_SupplychainSbomScan",
            45,
            2,
            1.9,
            91.0,
            "SupplychainSbomScanFailoverDrill_cyclonedx_cve_gate_Probe_006"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_007",
            "slsa_provenance_productiontrace",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "HyperScaleDB_SupplychainSbomScan",
            63,
            3,
            2.05,
            96.0,
            "SupplychainSbomScanProductionTrace_slsa_provenance_Probe_007"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_008",
            "sigstore_cosign_baseline",
            "O_N_LINEAR_SUPPLYCHAINSBOMSCAN",
            "DevProductivity_SupplychainSbomScan",
            95,
            4,
            2.2,
            93.1,
            "SupplychainSbomScanBaseline_sigstore_cosign_Probe_008"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_009",
            "secrets_entropy_hook_streamingload",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "RealTimeAds_SupplychainSbomScan",
            133,
            5,
            1.0,
            88.4,
            "SupplychainSbomScanStreamingLoad_secrets_entropy_hook_Probe_009"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_010",
            "dependency_pin_scaleout",
            "O_N_SQRT_N_SUPPLYCHAINSBOMSCAN",
            "DistributedKV_SupplychainSbomScan",
            175,
            1,
            1.15,
            82.5,
            "SupplychainSbomScanScaleOut_dependency_pin_Probe_010"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_011",
            "cyclonedx_cve_gate_latencybudget",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "CloudInfra_SupplychainSbomScan",
            245,
            2,
            1.3,
            73.8,
            "SupplychainSbomScanLatencyBudget_cyclonedx_cve_gate_Probe_011"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_012",
            "slsa_provenance_memoryceiling",
            "O_1_CONST_SUPPLYCHAINSBOMSCAN",
            "HyperScaleDB_SupplychainSbomScan",
            75,
            3,
            1.45,
            92.4,
            "SupplychainSbomScanMemoryCeiling_slsa_provenance_Probe_012"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_013",
            "sigstore_cosign_regressioncheck",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "DevProductivity_SupplychainSbomScan",
            93,
            4,
            1.6,
            89.4,
            "SupplychainSbomScanRegressionCheck_sigstore_cosign_Probe_013"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_014",
            "secrets_entropy_hook_zerodowntime",
            "O_N_LINEAR_SUPPLYCHAINSBOMSCAN",
            "RealTimeAds_SupplychainSbomScan",
            125,
            5,
            1.75,
            94.5,
            "SupplychainSbomScanZeroDowntime_secrets_entropy_hook_Probe_014"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_015",
            "dependency_pin_staffreview",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "DistributedKV_SupplychainSbomScan",
            163,
            1,
            1.9,
            89.8,
            "SupplychainSbomScanStaffReview_dependency_pin_Probe_015"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_016",
            "cyclonedx_cve_gate_edgeboundary",
            "O_N_SQRT_N_SUPPLYCHAINSBOMSCAN",
            "CloudInfra_SupplychainSbomScan",
            205,
            2,
            2.05,
            83.9,
            "SupplychainSbomScanEdgeBoundary_cyclonedx_cve_gate_Probe_016"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_017",
            "slsa_provenance_faultrecovery",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "HyperScaleDB_SupplychainSbomScan",
            190,
            3,
            2.2,
            75.2,
            "SupplychainSbomScanFaultRecovery_slsa_provenance_Probe_017"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_018",
            "sigstore_cosign_shardrebalance",
            "O_1_CONST_SUPPLYCHAINSBOMSCAN",
            "DevProductivity_SupplychainSbomScan",
            20,
            4,
            1.0,
            93.8,
            "SupplychainSbomScanShardRebalance_sigstore_cosign_Probe_018"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_019",
            "secrets_entropy_hook_lockcontention",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "RealTimeAds_SupplychainSbomScan",
            38,
            5,
            1.15,
            90.8,
            "SupplychainSbomScanLockContention_secrets_entropy_hook_Probe_019"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_020",
            "dependency_pin_invariantaudit",
            "O_N_LINEAR_SUPPLYCHAINSBOMSCAN",
            "DistributedKV_SupplychainSbomScan",
            70,
            1,
            1.3,
            86.1,
            "SupplychainSbomScanInvariantAudit_dependency_pin_Probe_020"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_021",
            "cyclonedx_cve_gate_failoverdrill",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "CloudInfra_SupplychainSbomScan",
            108,
            2,
            1.45,
            91.2,
            "SupplychainSbomScanFailoverDrill_cyclonedx_cve_gate_Probe_021"
        ));
        return batch;
    }

    private static List<SupplychainSbomScanScenarioSpec> loadPhaseTwoEntries() {
        List<SupplychainSbomScanScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_022",
            "slsa_provenance_lockcontention",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "FinTechLedger_SupplychainSbomScan",
            215,
            3,
            1.6,
            78.0,
            "SupplychainSbomScanLockContention_slsa_provenance_Probe_022"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_023",
            "sigstore_cosign_invariantaudit",
            "O_1_CONST_SUPPLYCHAINSBOMSCAN",
            "EdgeSecurity_SupplychainSbomScan",
            45,
            4,
            1.75,
            96.0,
            "SupplychainSbomScanInvariantAudit_sigstore_cosign_Probe_023"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_024",
            "secrets_entropy_hook_failoverdrill",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "CorePlatform_SupplychainSbomScan",
            63,
            5,
            1.9,
            93.6,
            "SupplychainSbomScanFailoverDrill_secrets_entropy_hook_Probe_024"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_025",
            "dependency_pin_productiontrace",
            "O_N_LINEAR_SUPPLYCHAINSBOMSCAN",
            "AutonomousML_SupplychainSbomScan",
            95,
            1,
            2.05,
            88.9,
            "SupplychainSbomScanProductionTrace_dependency_pin_Probe_025"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_026",
            "cyclonedx_cve_gate_baseline",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "StreamIngest_SupplychainSbomScan",
            133,
            2,
            2.2,
            84.2,
            "SupplychainSbomScanBaseline_cyclonedx_cve_gate_Probe_026"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_027",
            "slsa_provenance_streamingload",
            "O_N_SQRT_N_SUPPLYCHAINSBOMSCAN",
            "FinTechLedger_SupplychainSbomScan",
            175,
            3,
            1.0,
            78.3,
            "SupplychainSbomScanStreamingLoad_slsa_provenance_Probe_027"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_028",
            "sigstore_cosign_scaleout",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "EdgeSecurity_SupplychainSbomScan",
            245,
            4,
            1.15,
            79.4,
            "SupplychainSbomScanScaleOut_sigstore_cosign_Probe_028"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_029",
            "secrets_entropy_hook_latencybudget",
            "O_1_CONST_SUPPLYCHAINSBOMSCAN",
            "CorePlatform_SupplychainSbomScan",
            75,
            5,
            1.3,
            96.0,
            "SupplychainSbomScanLatencyBudget_secrets_entropy_hook_Probe_029"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_030",
            "dependency_pin_memoryceiling",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "AutonomousML_SupplychainSbomScan",
            93,
            1,
            1.45,
            95.0,
            "SupplychainSbomScanMemoryCeiling_dependency_pin_Probe_030"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_031",
            "cyclonedx_cve_gate_regressioncheck",
            "O_N_LINEAR_SUPPLYCHAINSBOMSCAN",
            "StreamIngest_SupplychainSbomScan",
            125,
            2,
            1.6,
            90.3,
            "SupplychainSbomScanRegressionCheck_cyclonedx_cve_gate_Probe_031"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_032",
            "slsa_provenance_zerodowntime",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "FinTechLedger_SupplychainSbomScan",
            163,
            3,
            1.75,
            85.6,
            "SupplychainSbomScanZeroDowntime_slsa_provenance_Probe_032"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_033",
            "sigstore_cosign_staffreview",
            "O_N_SQRT_N_SUPPLYCHAINSBOMSCAN",
            "EdgeSecurity_SupplychainSbomScan",
            205,
            4,
            1.9,
            79.7,
            "SupplychainSbomScanStaffReview_sigstore_cosign_Probe_033"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_034",
            "secrets_entropy_hook_edgeboundary",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "CorePlatform_SupplychainSbomScan",
            190,
            5,
            2.05,
            71.0,
            "SupplychainSbomScanEdgeBoundary_secrets_entropy_hook_Probe_034"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_035",
            "dependency_pin_faultrecovery",
            "O_1_CONST_SUPPLYCHAINSBOMSCAN",
            "AutonomousML_SupplychainSbomScan",
            20,
            1,
            2.2,
            96.0,
            "SupplychainSbomScanFaultRecovery_dependency_pin_Probe_035"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_036",
            "cyclonedx_cve_gate_shardrebalance",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "StreamIngest_SupplychainSbomScan",
            38,
            2,
            1.0,
            96.0,
            "SupplychainSbomScanShardRebalance_cyclonedx_cve_gate_Probe_036"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_037",
            "slsa_provenance_lockcontention",
            "O_N_LINEAR_SUPPLYCHAINSBOMSCAN",
            "FinTechLedger_SupplychainSbomScan",
            70,
            3,
            1.15,
            91.7,
            "SupplychainSbomScanLockContention_slsa_provenance_Probe_037"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_038",
            "sigstore_cosign_invariantaudit",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "EdgeSecurity_SupplychainSbomScan",
            108,
            4,
            1.3,
            87.0,
            "SupplychainSbomScanInvariantAudit_sigstore_cosign_Probe_038"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_039",
            "secrets_entropy_hook_failoverdrill",
            "O_N_SQRT_N_SUPPLYCHAINSBOMSCAN",
            "CorePlatform_SupplychainSbomScan",
            150,
            5,
            1.45,
            81.1,
            "SupplychainSbomScanFailoverDrill_secrets_entropy_hook_Probe_039"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_040",
            "dependency_pin_productiontrace",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "AutonomousML_SupplychainSbomScan",
            220,
            1,
            1.6,
            72.4,
            "SupplychainSbomScanProductionTrace_dependency_pin_Probe_040"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_041",
            "cyclonedx_cve_gate_baseline",
            "O_1_CONST_SUPPLYCHAINSBOMSCAN",
            "StreamIngest_SupplychainSbomScan",
            50,
            2,
            1.75,
            91.0,
            "SupplychainSbomScanBaseline_cyclonedx_cve_gate_Probe_041"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_042",
            "slsa_provenance_streamingload",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "FinTechLedger_SupplychainSbomScan",
            68,
            3,
            1.9,
            96.0,
            "SupplychainSbomScanStreamingLoad_slsa_provenance_Probe_042"
        ));
        return batch;
    }

    private static List<SupplychainSbomScanScenarioSpec> loadPhaseThreeEntries() {
        List<SupplychainSbomScanScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_043",
            "sigstore_cosign_productiontrace",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "RealTimeAds_SupplychainSbomScan",
            133,
            4,
            2.05,
            89.8,
            "SupplychainSbomScanProductionTrace_sigstore_cosign_Probe_043"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_044",
            "secrets_entropy_hook_baseline",
            "O_N_SQRT_N_SUPPLYCHAINSBOMSCAN",
            "DistributedKV_SupplychainSbomScan",
            175,
            5,
            2.2,
            83.9,
            "SupplychainSbomScanBaseline_secrets_entropy_hook_Probe_044"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_045",
            "dependency_pin_streamingload",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "CloudInfra_SupplychainSbomScan",
            245,
            1,
            1.0,
            75.2,
            "SupplychainSbomScanStreamingLoad_dependency_pin_Probe_045"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_046",
            "cyclonedx_cve_gate_scaleout",
            "O_1_CONST_SUPPLYCHAINSBOMSCAN",
            "HyperScaleDB_SupplychainSbomScan",
            75,
            2,
            1.15,
            93.8,
            "SupplychainSbomScanScaleOut_cyclonedx_cve_gate_Probe_046"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_047",
            "slsa_provenance_latencybudget",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "DevProductivity_SupplychainSbomScan",
            93,
            3,
            1.3,
            90.8,
            "SupplychainSbomScanLatencyBudget_slsa_provenance_Probe_047"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_048",
            "sigstore_cosign_memoryceiling",
            "O_N_LINEAR_SUPPLYCHAINSBOMSCAN",
            "RealTimeAds_SupplychainSbomScan",
            125,
            4,
            1.45,
            86.1,
            "SupplychainSbomScanMemoryCeiling_sigstore_cosign_Probe_048"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_049",
            "secrets_entropy_hook_regressioncheck",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "DistributedKV_SupplychainSbomScan",
            163,
            5,
            1.6,
            91.2,
            "SupplychainSbomScanRegressionCheck_secrets_entropy_hook_Probe_049"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_050",
            "dependency_pin_zerodowntime",
            "O_N_SQRT_N_SUPPLYCHAINSBOMSCAN",
            "CloudInfra_SupplychainSbomScan",
            205,
            1,
            1.75,
            85.3,
            "SupplychainSbomScanZeroDowntime_dependency_pin_Probe_050"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_051",
            "cyclonedx_cve_gate_staffreview",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "HyperScaleDB_SupplychainSbomScan",
            190,
            2,
            1.9,
            76.6,
            "SupplychainSbomScanStaffReview_cyclonedx_cve_gate_Probe_051"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_052",
            "slsa_provenance_edgeboundary",
            "O_1_CONST_SUPPLYCHAINSBOMSCAN",
            "DevProductivity_SupplychainSbomScan",
            20,
            3,
            2.05,
            95.2,
            "SupplychainSbomScanEdgeBoundary_slsa_provenance_Probe_052"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_053",
            "sigstore_cosign_faultrecovery",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "RealTimeAds_SupplychainSbomScan",
            38,
            4,
            2.2,
            92.2,
            "SupplychainSbomScanFaultRecovery_sigstore_cosign_Probe_053"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_054",
            "secrets_entropy_hook_shardrebalance",
            "O_N_LINEAR_SUPPLYCHAINSBOMSCAN",
            "DistributedKV_SupplychainSbomScan",
            70,
            5,
            1.0,
            87.5,
            "SupplychainSbomScanShardRebalance_secrets_entropy_hook_Probe_054"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_055",
            "dependency_pin_lockcontention",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "CloudInfra_SupplychainSbomScan",
            108,
            1,
            1.15,
            82.8,
            "SupplychainSbomScanLockContention_dependency_pin_Probe_055"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_056",
            "cyclonedx_cve_gate_invariantaudit",
            "O_N_SQRT_N_SUPPLYCHAINSBOMSCAN",
            "HyperScaleDB_SupplychainSbomScan",
            150,
            2,
            1.3,
            86.7,
            "SupplychainSbomScanInvariantAudit_cyclonedx_cve_gate_Probe_056"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_057",
            "slsa_provenance_failoverdrill",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "DevProductivity_SupplychainSbomScan",
            220,
            3,
            1.45,
            78.0,
            "SupplychainSbomScanFailoverDrill_slsa_provenance_Probe_057"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_058",
            "sigstore_cosign_productiontrace",
            "O_1_CONST_SUPPLYCHAINSBOMSCAN",
            "RealTimeAds_SupplychainSbomScan",
            50,
            4,
            1.6,
            96.0,
            "SupplychainSbomScanProductionTrace_sigstore_cosign_Probe_058"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_059",
            "secrets_entropy_hook_baseline",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "DistributedKV_SupplychainSbomScan",
            68,
            5,
            1.75,
            93.6,
            "SupplychainSbomScanBaseline_secrets_entropy_hook_Probe_059"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_060",
            "dependency_pin_streamingload",
            "O_N_LINEAR_SUPPLYCHAINSBOMSCAN",
            "CloudInfra_SupplychainSbomScan",
            100,
            1,
            1.9,
            88.9,
            "SupplychainSbomScanStreamingLoad_dependency_pin_Probe_060"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_061",
            "cyclonedx_cve_gate_scaleout",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "HyperScaleDB_SupplychainSbomScan",
            138,
            2,
            2.05,
            84.2,
            "SupplychainSbomScanScaleOut_cyclonedx_cve_gate_Probe_061"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_062",
            "slsa_provenance_latencybudget",
            "O_N_SQRT_N_SUPPLYCHAINSBOMSCAN",
            "DevProductivity_SupplychainSbomScan",
            180,
            3,
            2.2,
            78.3,
            "SupplychainSbomScanLatencyBudget_slsa_provenance_Probe_062"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_063",
            "sigstore_cosign_memoryceiling",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "RealTimeAds_SupplychainSbomScan",
            250,
            4,
            1.0,
            79.4,
            "SupplychainSbomScanMemoryCeiling_sigstore_cosign_Probe_063"
        ));
        return batch;
    }

    private static List<SupplychainSbomScanScenarioSpec> loadPhaseFourEntries() {
        List<SupplychainSbomScanScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_064",
            "secrets_entropy_hook_scaleout",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "AutonomousML_SupplychainSbomScan",
            93,
            5,
            1.15,
            96.0,
            "SupplychainSbomScanScaleOut_secrets_entropy_hook_Probe_064"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_065",
            "dependency_pin_latencybudget",
            "O_N_LINEAR_SUPPLYCHAINSBOMSCAN",
            "StreamIngest_SupplychainSbomScan",
            125,
            1,
            1.3,
            91.7,
            "SupplychainSbomScanLatencyBudget_dependency_pin_Probe_065"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_066",
            "cyclonedx_cve_gate_memoryceiling",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "FinTechLedger_SupplychainSbomScan",
            163,
            2,
            1.45,
            87.0,
            "SupplychainSbomScanMemoryCeiling_cyclonedx_cve_gate_Probe_066"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_067",
            "slsa_provenance_regressioncheck",
            "O_N_SQRT_N_SUPPLYCHAINSBOMSCAN",
            "EdgeSecurity_SupplychainSbomScan",
            205,
            3,
            1.6,
            81.1,
            "SupplychainSbomScanRegressionCheck_slsa_provenance_Probe_067"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_068",
            "sigstore_cosign_zerodowntime",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "CorePlatform_SupplychainSbomScan",
            190,
            4,
            1.75,
            72.4,
            "SupplychainSbomScanZeroDowntime_sigstore_cosign_Probe_068"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_069",
            "secrets_entropy_hook_staffreview",
            "O_1_CONST_SUPPLYCHAINSBOMSCAN",
            "AutonomousML_SupplychainSbomScan",
            20,
            5,
            1.9,
            91.0,
            "SupplychainSbomScanStaffReview_secrets_entropy_hook_Probe_069"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_070",
            "dependency_pin_edgeboundary",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "StreamIngest_SupplychainSbomScan",
            38,
            1,
            2.05,
            96.0,
            "SupplychainSbomScanEdgeBoundary_dependency_pin_Probe_070"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_071",
            "cyclonedx_cve_gate_faultrecovery",
            "O_N_LINEAR_SUPPLYCHAINSBOMSCAN",
            "FinTechLedger_SupplychainSbomScan",
            70,
            2,
            2.2,
            93.1,
            "SupplychainSbomScanFaultRecovery_cyclonedx_cve_gate_Probe_071"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_072",
            "slsa_provenance_shardrebalance",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "EdgeSecurity_SupplychainSbomScan",
            108,
            3,
            1.0,
            88.4,
            "SupplychainSbomScanShardRebalance_slsa_provenance_Probe_072"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_073",
            "sigstore_cosign_lockcontention",
            "O_N_SQRT_N_SUPPLYCHAINSBOMSCAN",
            "CorePlatform_SupplychainSbomScan",
            150,
            4,
            1.15,
            82.5,
            "SupplychainSbomScanLockContention_sigstore_cosign_Probe_073"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_074",
            "secrets_entropy_hook_invariantaudit",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "AutonomousML_SupplychainSbomScan",
            220,
            5,
            1.3,
            73.8,
            "SupplychainSbomScanInvariantAudit_secrets_entropy_hook_Probe_074"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_075",
            "dependency_pin_failoverdrill",
            "O_1_CONST_SUPPLYCHAINSBOMSCAN",
            "StreamIngest_SupplychainSbomScan",
            50,
            1,
            1.45,
            92.4,
            "SupplychainSbomScanFailoverDrill_dependency_pin_Probe_075"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_076",
            "cyclonedx_cve_gate_productiontrace",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "FinTechLedger_SupplychainSbomScan",
            68,
            2,
            1.6,
            89.4,
            "SupplychainSbomScanProductionTrace_cyclonedx_cve_gate_Probe_076"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_077",
            "slsa_provenance_baseline",
            "O_N_LINEAR_SUPPLYCHAINSBOMSCAN",
            "EdgeSecurity_SupplychainSbomScan",
            100,
            3,
            1.75,
            94.5,
            "SupplychainSbomScanBaseline_slsa_provenance_Probe_077"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_078",
            "sigstore_cosign_streamingload",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "CorePlatform_SupplychainSbomScan",
            138,
            4,
            1.9,
            89.8,
            "SupplychainSbomScanStreamingLoad_sigstore_cosign_Probe_078"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_079",
            "secrets_entropy_hook_scaleout",
            "O_N_SQRT_N_SUPPLYCHAINSBOMSCAN",
            "AutonomousML_SupplychainSbomScan",
            180,
            5,
            2.05,
            83.9,
            "SupplychainSbomScanScaleOut_secrets_entropy_hook_Probe_079"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_080",
            "dependency_pin_latencybudget",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "StreamIngest_SupplychainSbomScan",
            250,
            1,
            2.2,
            75.2,
            "SupplychainSbomScanLatencyBudget_dependency_pin_Probe_080"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_081",
            "cyclonedx_cve_gate_memoryceiling",
            "O_1_CONST_SUPPLYCHAINSBOMSCAN",
            "FinTechLedger_SupplychainSbomScan",
            80,
            2,
            1.0,
            93.8,
            "SupplychainSbomScanMemoryCeiling_cyclonedx_cve_gate_Probe_081"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_082",
            "slsa_provenance_regressioncheck",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "EdgeSecurity_SupplychainSbomScan",
            98,
            3,
            1.15,
            90.8,
            "SupplychainSbomScanRegressionCheck_slsa_provenance_Probe_082"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_083",
            "sigstore_cosign_zerodowntime",
            "O_N_LINEAR_SUPPLYCHAINSBOMSCAN",
            "CorePlatform_SupplychainSbomScan",
            130,
            4,
            1.3,
            86.1,
            "SupplychainSbomScanZeroDowntime_sigstore_cosign_Probe_083"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_084",
            "secrets_entropy_hook_staffreview",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "AutonomousML_SupplychainSbomScan",
            168,
            5,
            1.45,
            91.2,
            "SupplychainSbomScanStaffReview_secrets_entropy_hook_Probe_084"
        ));
        return batch;
    }

    private static List<SupplychainSbomScanScenarioSpec> loadPhaseFiveEntries() {
        List<SupplychainSbomScanScenarioSpec> batch = new ArrayList<>(22);
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_085",
            "dependency_pin_regressioncheck",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "HyperScaleDB_SupplychainSbomScan",
            190,
            1,
            1.6,
            78.0,
            "SupplychainSbomScanRegressionCheck_dependency_pin_Probe_085"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_086",
            "cyclonedx_cve_gate_zerodowntime",
            "O_1_CONST_SUPPLYCHAINSBOMSCAN",
            "DevProductivity_SupplychainSbomScan",
            20,
            2,
            1.75,
            96.0,
            "SupplychainSbomScanZeroDowntime_cyclonedx_cve_gate_Probe_086"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_087",
            "slsa_provenance_staffreview",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "RealTimeAds_SupplychainSbomScan",
            38,
            3,
            1.9,
            93.6,
            "SupplychainSbomScanStaffReview_slsa_provenance_Probe_087"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_088",
            "sigstore_cosign_edgeboundary",
            "O_N_LINEAR_SUPPLYCHAINSBOMSCAN",
            "DistributedKV_SupplychainSbomScan",
            70,
            4,
            2.05,
            88.9,
            "SupplychainSbomScanEdgeBoundary_sigstore_cosign_Probe_088"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_089",
            "secrets_entropy_hook_faultrecovery",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "CloudInfra_SupplychainSbomScan",
            108,
            5,
            2.2,
            84.2,
            "SupplychainSbomScanFaultRecovery_secrets_entropy_hook_Probe_089"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_090",
            "dependency_pin_shardrebalance",
            "O_N_SQRT_N_SUPPLYCHAINSBOMSCAN",
            "HyperScaleDB_SupplychainSbomScan",
            150,
            1,
            1.0,
            78.3,
            "SupplychainSbomScanShardRebalance_dependency_pin_Probe_090"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_091",
            "cyclonedx_cve_gate_lockcontention",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "DevProductivity_SupplychainSbomScan",
            220,
            2,
            1.15,
            79.4,
            "SupplychainSbomScanLockContention_cyclonedx_cve_gate_Probe_091"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_092",
            "slsa_provenance_invariantaudit",
            "O_1_CONST_SUPPLYCHAINSBOMSCAN",
            "RealTimeAds_SupplychainSbomScan",
            50,
            3,
            1.3,
            96.0,
            "SupplychainSbomScanInvariantAudit_slsa_provenance_Probe_092"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_093",
            "sigstore_cosign_failoverdrill",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "DistributedKV_SupplychainSbomScan",
            68,
            4,
            1.45,
            95.0,
            "SupplychainSbomScanFailoverDrill_sigstore_cosign_Probe_093"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_094",
            "secrets_entropy_hook_productiontrace",
            "O_N_LINEAR_SUPPLYCHAINSBOMSCAN",
            "CloudInfra_SupplychainSbomScan",
            100,
            5,
            1.6,
            90.3,
            "SupplychainSbomScanProductionTrace_secrets_entropy_hook_Probe_094"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_095",
            "dependency_pin_baseline",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "HyperScaleDB_SupplychainSbomScan",
            138,
            1,
            1.75,
            85.6,
            "SupplychainSbomScanBaseline_dependency_pin_Probe_095"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_096",
            "cyclonedx_cve_gate_streamingload",
            "O_N_SQRT_N_SUPPLYCHAINSBOMSCAN",
            "DevProductivity_SupplychainSbomScan",
            180,
            2,
            1.9,
            79.7,
            "SupplychainSbomScanStreamingLoad_cyclonedx_cve_gate_Probe_096"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_097",
            "slsa_provenance_scaleout",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "RealTimeAds_SupplychainSbomScan",
            250,
            3,
            2.05,
            71.0,
            "SupplychainSbomScanScaleOut_slsa_provenance_Probe_097"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_098",
            "sigstore_cosign_latencybudget",
            "O_1_CONST_SUPPLYCHAINSBOMSCAN",
            "DistributedKV_SupplychainSbomScan",
            80,
            4,
            2.2,
            96.0,
            "SupplychainSbomScanLatencyBudget_sigstore_cosign_Probe_098"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_099",
            "secrets_entropy_hook_memoryceiling",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "CloudInfra_SupplychainSbomScan",
            98,
            5,
            1.0,
            96.0,
            "SupplychainSbomScanMemoryCeiling_secrets_entropy_hook_Probe_099"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_100",
            "dependency_pin_regressioncheck",
            "O_N_LINEAR_SUPPLYCHAINSBOMSCAN",
            "HyperScaleDB_SupplychainSbomScan",
            130,
            1,
            1.15,
            91.7,
            "SupplychainSbomScanRegressionCheck_dependency_pin_Probe_100"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_cyclonedx_cve_gate_101",
            "cyclonedx_cve_gate_zerodowntime",
            "O_N_LOG_N_SUPPLYCHAINSBOMSCAN",
            "DevProductivity_SupplychainSbomScan",
            168,
            2,
            1.3,
            87.0,
            "SupplychainSbomScanZeroDowntime_cyclonedx_cve_gate_Probe_101"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_slsa_provenance_102",
            "slsa_provenance_staffreview",
            "O_N_SQRT_N_SUPPLYCHAINSBOMSCAN",
            "RealTimeAds_SupplychainSbomScan",
            125,
            3,
            1.45,
            81.1,
            "SupplychainSbomScanStaffReview_slsa_provenance_Probe_102"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_sigstore_cosign_103",
            "sigstore_cosign_edgeboundary",
            "O_N_2_QUAD_SUPPLYCHAINSBOMSCAN",
            "DistributedKV_SupplychainSbomScan",
            195,
            4,
            1.6,
            72.4,
            "SupplychainSbomScanEdgeBoundary_sigstore_cosign_Probe_103"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_secrets_entropy_hook_104",
            "secrets_entropy_hook_faultrecovery",
            "O_1_CONST_SUPPLYCHAINSBOMSCAN",
            "CloudInfra_SupplychainSbomScan",
            25,
            5,
            1.75,
            91.0,
            "SupplychainSbomScanFaultRecovery_secrets_entropy_hook_Probe_104"
        ));
        batch.add(new SupplychainSbomScanScenarioSpec(
            "supplychain_sbom_scan_dependency_pin_105",
            "dependency_pin_shardrebalance",
            "O_LOG_N_SUPPLYCHAINSBOMSCAN",
            "HyperScaleDB_SupplychainSbomScan",
            43,
            1,
            1.9,
            96.0,
            "SupplychainSbomScanShardRebalance_dependency_pin_Probe_105"
        ));
        return batch;
    }

    public double computeSupplychainSbomScanCyclonedxCveGateMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SupplychainSbomScan.cyclonedx_cve_gate");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.3);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 120) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSupplychainSbomScanSlsaProvenanceMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SupplychainSbomScan.slsa_provenance");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.4);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 145) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSupplychainSbomScanSigstoreCosignMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SupplychainSbomScan.sigstore_cosign");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.5);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 170) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSupplychainSbomScanSecretsEntropyHookMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SupplychainSbomScan.secrets_entropy_hook");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.6);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 195) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

    public double computeSupplychainSbomScanDependencyPinMasteryIndex(double rawPrecision, int attemptsCount, long medianLatencyMs) {
        if (attemptsCount <= 0 || rawPrecision < 0.0 || rawPrecision > 100.0) {
            throw new IllegalArgumentException("Invalid metrics for SupplychainSbomScan.dependency_pin");
        }
        double decayFactor = Math.max(0.65, 1.0 - (attemptsCount - 1) * 0.7);
        double latencyPenalty = Math.min(18.0, Math.max(0.0, (medianLatencyMs - 220) / 35.0));
        return Math.round(Math.max(0.0, rawPrecision * decayFactor - latencyPenalty) * 100.0) / 100.0;
    }

}
