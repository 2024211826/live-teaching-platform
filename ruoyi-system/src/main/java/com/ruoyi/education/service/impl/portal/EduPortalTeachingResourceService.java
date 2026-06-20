package com.ruoyi.education.service.impl.portal;

import java.util.Date;
import java.util.List;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.education.constant.EduStatusConstants;
import com.ruoyi.education.domain.EduCourseMaterial;
import com.ruoyi.education.domain.EduExam;
import com.ruoyi.education.domain.EduExamQuestion;
import com.ruoyi.education.domain.EduExamSubmit;
import com.ruoyi.education.domain.EduHomework;
import com.ruoyi.education.domain.EduHomeworkSubmit;
import com.ruoyi.education.domain.vo.course.CourseAccessResult;
import com.ruoyi.education.domain.vo.portal.PortalExamDetailVO;
import com.ruoyi.education.service.course.IEduCourseEnrollService;
import com.ruoyi.education.service.course.IEduCourseMaterialService;
import com.ruoyi.education.service.resource.IEduExamQuestionService;
import com.ruoyi.education.service.resource.IEduExamService;
import com.ruoyi.education.service.resource.IEduExamSubmitService;
import com.ruoyi.education.service.resource.IEduHomeworkService;
import com.ruoyi.education.service.resource.IEduHomeworkSubmitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 学生端教学资源服务
 *
 * @author ruoyi
 */
@Service
public class EduPortalTeachingResourceService
{
    @Autowired
    private IEduCourseEnrollService eduCourseEnrollService;

    @Autowired
    private IEduCourseMaterialService eduCourseMaterialService;

    @Autowired
    private IEduHomeworkService eduHomeworkService;

    @Autowired
    private IEduHomeworkSubmitService eduHomeworkSubmitService;

    @Autowired
    private IEduExamService eduExamService;

    @Autowired
    private IEduExamQuestionService eduExamQuestionService;

    @Autowired
    private IEduExamSubmitService eduExamSubmitService;

    public List<EduCourseMaterial> selectCourseMaterials(Long courseId, EduCourseMaterial query, Long studentId)
    {
        validateCourseAccess(courseId, studentId);
        if (query == null)
        {
            query = new EduCourseMaterial();
        }
        query.setCourseId(courseId);
        query.setStatus(EduStatusConstants.MATERIAL_NORMAL);
        return eduCourseMaterialService.selectEduCourseMaterialList(query);
    }

    @Transactional
    public EduCourseMaterial downloadCourseMaterial(Long courseId, Long materialId, Long studentId)
    {
        validateCourseAccess(courseId, studentId);
        EduCourseMaterial material = requireMaterial(courseId, materialId);
        eduCourseMaterialService.increaseEduCourseMaterialDownloadCount(materialId);
        return eduCourseMaterialService.selectEduCourseMaterialByMaterialId(material.getMaterialId());
    }

    public List<EduHomework> selectCourseHomeworks(Long courseId, EduHomework query, Long studentId)
    {
        validateCourseAccess(courseId, studentId);
        if (query == null)
        {
            query = new EduHomework();
        }
        query.setCourseId(courseId);
        query.setStatus(EduStatusConstants.HOMEWORK_PUBLISHED);
        return eduHomeworkService.selectEduHomeworkList(query);
    }

    @Transactional
    public EduHomeworkSubmit submitHomework(Long courseId, Long homeworkId, EduHomeworkSubmit payload,
            Long studentId, Long userId, String username)
    {
        validateCourseAccess(courseId, studentId);
        EduHomework homework = requireHomework(courseId, homeworkId);
        validateHomeworkSubmit(homework, payload);

        EduHomeworkSubmit submit = new EduHomeworkSubmit();
        submit.setHomeworkId(homeworkId);
        submit.setStudentId(studentId);
        submit.setUserId(userId);
        submit.setAnswerContent(payload.getAnswerContent().trim());
        submit.setAttachmentUrl(payload.getAttachmentUrl());
        submit.setSubmitTime(new Date());
        submit.setStatus(EduStatusConstants.HOMEWORK_SUBMITTED);
        submit.setCreateBy(username);

        EduHomeworkSubmit old = selectStudentHomeworkSubmit(homeworkId, studentId);
        if (old == null)
        {
            eduHomeworkSubmitService.insertEduHomeworkSubmit(submit);
            return submit;
        }
        submit.setSubmitId(old.getSubmitId());
        submit.setUpdateBy(username);
        eduHomeworkSubmitService.updateEduHomeworkSubmit(submit);
        return eduHomeworkSubmitService.selectEduHomeworkSubmitBySubmitId(old.getSubmitId());
    }

    public List<EduExam> selectCourseExams(Long courseId, EduExam query, Long studentId)
    {
        validateCourseAccess(courseId, studentId);
        if (query == null)
        {
            query = new EduExam();
        }
        query.setCourseId(courseId);
        query.setStatus(EduStatusConstants.EXAM_PUBLISHED);
        return eduExamService.selectEduExamList(query);
    }

    public PortalExamDetailVO selectExamDetail(Long courseId, Long examId, Long studentId)
    {
        validateCourseAccess(courseId, studentId);
        EduExam exam = requireExam(courseId, examId);
        PortalExamDetailVO detail = new PortalExamDetailVO();
        detail.setExam(exam);
        detail.setQuestions(selectVisibleQuestions(examId));
        detail.setSubmit(selectStudentExamSubmit(examId, studentId));
        return detail;
    }

    @Transactional
    public EduExamSubmit submitExam(Long courseId, Long examId, EduExamSubmit payload, Long studentId, Long userId,
            String username)
    {
        validateCourseAccess(courseId, studentId);
        EduExam exam = requireExam(courseId, examId);
        validateExamSubmit(exam, payload);

        EduExamSubmit submit = new EduExamSubmit();
        submit.setExamId(examId);
        submit.setStudentId(studentId);
        submit.setUserId(userId);
        submit.setAnswerContent(payload.getAnswerContent().trim());
        submit.setDuration(payload.getDuration());
        submit.setSubmitTime(new Date());
        submit.setStatus(EduStatusConstants.EXAM_SUBMITTED);
        submit.setCreateBy(username);

        EduExamSubmit old = selectStudentExamSubmit(examId, studentId);
        if (old == null)
        {
            eduExamSubmitService.insertEduExamSubmit(submit);
            return submit;
        }
        submit.setSubmitId(old.getSubmitId());
        submit.setUpdateBy(username);
        eduExamSubmitService.updateEduExamSubmit(submit);
        return eduExamSubmitService.selectEduExamSubmitBySubmitId(old.getSubmitId());
    }

    private void validateCourseAccess(Long courseId, Long studentId)
    {
        CourseAccessResult access = eduCourseEnrollService.checkCourseAccess(studentId, courseId);
        if (!access.isHasAccess())
        {
            throw new ServiceException(access.getReason());
        }
    }

    private EduCourseMaterial requireMaterial(Long courseId, Long materialId)
    {
        EduCourseMaterial material = eduCourseMaterialService.selectEduCourseMaterialByMaterialId(materialId);
        if (material == null || !courseId.equals(material.getCourseId())
                || !EduStatusConstants.MATERIAL_NORMAL.equals(material.getStatus()))
        {
            throw new ServiceException("课程资料不存在或不可用");
        }
        return material;
    }

    private EduHomework requireHomework(Long courseId, Long homeworkId)
    {
        EduHomework homework = eduHomeworkService.selectEduHomeworkByHomeworkId(homeworkId);
        if (homework == null || !courseId.equals(homework.getCourseId())
                || !EduStatusConstants.HOMEWORK_PUBLISHED.equals(homework.getStatus()))
        {
            throw new ServiceException("作业不存在或未发布");
        }
        return homework;
    }

    private EduExam requireExam(Long courseId, Long examId)
    {
        EduExam exam = eduExamService.selectEduExamByExamId(examId);
        if (exam == null || !courseId.equals(exam.getCourseId())
                || !EduStatusConstants.EXAM_PUBLISHED.equals(exam.getStatus()))
        {
            throw new ServiceException("考试不存在或未发布");
        }
        return exam;
    }

    private List<EduExamQuestion> selectVisibleQuestions(Long examId)
    {
        EduExamQuestion query = new EduExamQuestion();
        query.setExamId(examId);
        query.setStatus(EduStatusConstants.EXAM_QUESTION_NORMAL);
        List<EduExamQuestion> questions = eduExamQuestionService.selectEduExamQuestionList(query);
        for (EduExamQuestion question : questions)
        {
            question.setAnswer(null);
            question.setAnalysis(null);
        }
        return questions;
    }

    private EduHomeworkSubmit selectStudentHomeworkSubmit(Long homeworkId, Long studentId)
    {
        EduHomeworkSubmit query = new EduHomeworkSubmit();
        query.setHomeworkId(homeworkId);
        query.setStudentId(studentId);
        List<EduHomeworkSubmit> submits = eduHomeworkSubmitService.selectEduHomeworkSubmitList(query);
        return submits.isEmpty() ? null : submits.get(0);
    }

    private EduExamSubmit selectStudentExamSubmit(Long examId, Long studentId)
    {
        EduExamSubmit query = new EduExamSubmit();
        query.setExamId(examId);
        query.setStudentId(studentId);
        List<EduExamSubmit> submits = eduExamSubmitService.selectEduExamSubmitList(query);
        return submits.isEmpty() ? null : submits.get(0);
    }

    private void validateHomeworkSubmit(EduHomework homework, EduHomeworkSubmit payload)
    {
        if (payload == null || StringUtils.isBlank(payload.getAnswerContent()))
        {
            throw new ServiceException("作业提交内容不能为空");
        }
        if (homework.getDeadline() != null && homework.getDeadline().before(new Date()))
        {
            throw new ServiceException("作业已截止");
        }
    }

    private void validateExamSubmit(EduExam exam, EduExamSubmit payload)
    {
        Date now = new Date();
        if (payload == null || StringUtils.isBlank(payload.getAnswerContent()))
        {
            throw new ServiceException("考试答题内容不能为空");
        }
        if (exam.getStartTime() != null && exam.getStartTime().after(now))
        {
            throw new ServiceException("考试尚未开始");
        }
        if (exam.getEndTime() != null && exam.getEndTime().before(now))
        {
            throw new ServiceException("考试已结束");
        }
    }
}

