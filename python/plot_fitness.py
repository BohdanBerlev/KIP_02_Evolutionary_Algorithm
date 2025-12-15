import pandas as pd
import matplotlib.pyplot as plt
import seaborn as sns

# ---------- Config ----------
BEST_CURVE_FILE = "fitness_best.csv"
SUMMARY_FILE = "summary_results.csv"

sns.set(style="whitegrid")
plt.rcParams["figure.dpi"] = 120

# ---------- Load data ----------
best_df = pd.read_csv(BEST_CURVE_FILE)
summary_df = pd.read_csv(SUMMARY_FILE)

# ---------- Grafik A: Best-Fitness-Verlauf (alle Methoden) ----------
plt.figure(figsize=(10, 6))
for col in best_df.columns[1:]:
    plt.plot(best_df["Generation"], best_df[col], label=col)

plt.xlabel("Generation")
plt.ylabel("Best Fitness")
plt.title("Best-Fitness-Verlauf aller Selektionsstrategien")
plt.legend(
    loc="center right",
    bbox_to_anchor=(0.98, 0.65),
    frameon=True
)
plt.tight_layout()
plt.savefig("plot_best_all_methods.png")
plt.close()

# ---------- Grafik B: Einzelplots 2×4 ----------
methods = best_df.columns[1:]
fig, axes = plt.subplots(2, 4, figsize=(16, 8), sharex=True, sharey=True)
axes = axes.flatten()

for ax, method in zip(axes, methods):
    ax.plot(best_df["Generation"], best_df[method])
    ax.set_title(method)
    ax.set_xlabel("Gen")
    ax.set_ylabel("Fitness")

plt.suptitle("Best-Fitness-Verlauf pro Selektionsstrategie", fontsize=14)
plt.tight_layout()
plt.savefig("plot_best_grid.png")
plt.close()

# ---------- Grafik C: Balkendiagramm Endfitness (mit StdDev) ----------
plt.figure(figsize=(10, 6))

x = range(len(summary_df))
plt.bar(
    x,
    summary_df["AvgFinal"],
    yerr=summary_df["StdDevFinal"],
    capsize=5
)

plt.xticks(x, summary_df["Method"], rotation=45, ha="right")
plt.ylabel("Durchschnittliche Endfitness")
plt.title("Vergleich der durchschnittlichen Endfitness")
plt.tight_layout()
plt.savefig("plot_avg_final_fitness.png")
plt.close()


# ---------- Grafik D: Boxplot Endfitness ----------
plt.figure(figsize=(10, 6))
sns.boxplot(data=summary_df, x="Method", y="AvgFinal")
plt.xticks(rotation=45, ha="right")
plt.ylabel("Endfitness")
plt.title("Streuung der Endfitness pro Selektionsstrategie")
plt.tight_layout()
plt.savefig("plot_box_final_fitness.png")
plt.close()

print("✅ Alle Grafiken erfolgreich erstellt.")
