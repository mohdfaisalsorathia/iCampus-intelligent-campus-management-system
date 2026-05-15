import os
import glob

files = glob.glob('c:/Users/mohdf/eclipse-workspace/iCampus_final/src/main/webapp/*.jsp')
for f in files:
    with open(f, 'r', encoding='utf-8') as file:
        content = file.read()
    if '<%@ page' not in content:
        with open(f, 'w', encoding='utf-8') as file:
            file.write('<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>\n' + content)
        print(f"Added page directive to {f}")
