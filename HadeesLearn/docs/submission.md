# Hadees Learn Submission Guide

## Included evidence

- Main data: `app/src/main/assets/hadith.json` — 74 entries.
- Main code: `HadithData.java`, `HomeActivity.java`, `HadithDetailActivity.java`.
- Main output screens: Welcome, Login, Dashboard, Hadith Library and Hadith Detail.
- Feasibility study: `docs/feasibility-study.pdf` and its Markdown source.

## Required Android Studio screenshot

Open the project in Android Studio, open `HadithDetailActivity.java` or `activity_hadith_detail.xml`, maximize Android Studio, keep the operating-system taskbar visible, and capture the **full screen**. Also capture the running app's library/detail output and the GitHub repository page after pushing the project.

This source package includes the code and submission instructions; an actual Android Studio IDE screenshot must be captured on the student computer because Android Studio/emulator and the student's taskbar are device-specific.

## Suggested repository steps

```bash
git init
git add .
git commit -m "Add 74-hadith Hadees Learn app"
git branch -M main
git remote add origin <your-github-repository-url>
git push -u origin main
```
